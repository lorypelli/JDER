import org.jetbrains.kotlin.gradle.dsl.JvmDefaultMode
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.compose)
    alias(libs.plugins.spotless)
}

group = "com.jder"

repositories {
    google()
    mavenCentral()
}

val proguard = configurations.create("proguard")

dependencies { proguard(libs.proguard) }

kotlin {
    js {
        outputModuleName = "app"
        browser()
        useEsModules()
        binaries.executable()
        compilerOptions {
            target = "es2020"
            optIn.add("kotlin.js.ExperimentalWasmJsInterop")
        }
    }
    jvm {
        compilerOptions {
            jvmTarget = JvmTarget.JVM_21
            jvmDefault = JvmDefaultMode.NO_COMPATIBILITY
            freeCompilerArgs.add("-Xjdk-release=21")
        }
    }
    sourceSets {
        commonMain.dependencies {
            implementation(libs.bundles.compose)
            implementation(libs.kotlinx.serialization.json)
        }
        jvmMain.dependencies {
            implementation(libs.bundles.compose.desktop)
        }
    }
}

compose.desktop.application {
    mainClass = "com.jder.MainKt"
    nativeDistributions {
        val icon = file("src/web/icon.png")
        macOS.iconFile = icon
        windows.iconFile = icon
        linux.iconFile = icon
    }
}

spotless {
    kotlin {
        target("src/*/kotlin/**/*.kt", "worker/src/*/kotlin/**/*.kt")
        ktfmt().kotlinlangStyle()
    }
    kotlinGradle {
        target("*.gradle.kts", "worker/*.gradle.kts")
        ktfmt().kotlinlangStyle()
    }
}

tasks.named<ProcessResources>("jvmProcessResources") {
    from("src/web/icon.png")
    from("src/web/shared.json")
    from("src/web/screenshots") { into("screenshots") }
    from("src/web/fonts") { into("fonts") }
}

tasks.named<Jar>("jvmJar") {
    archiveFileName = "JDER.jar"
    manifest.attributes["Main-Class"] = "com.jder.MainKt"
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from({ configurations["jvmRuntimeClasspath"].map { if (it.isDirectory) it else zipTree(it) } })
}

tasks.register<JavaExec>("minifiedJar") {
    val source = tasks.named<Jar>("jvmJar").flatMap { it.archiveFile }
    val minified = layout.buildDirectory.file("minified/JDER.jar")
    inputs.files(source)
    inputs.file("proguard-rules.pro")
    outputs.file(minified)
    classpath = proguard
    mainClass = "proguard.ProGuard"
    argumentProviders.add {
        listOf(
            "-injars",
            "\"${source.get().asFile}\"(!META-INF/versions/**)",
            "-outjars",
            "\"${minified.get().asFile}\"",
            "@proguard-rules.pro",
        )
    }
}

tasks.register<Sync>("webApp") {
    from(tasks.named("jsProductionExecutableCompileSync"))
    into("build/js/app")
    dependsOn(":kotlinNpmInstall")
}
