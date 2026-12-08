plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.serialization)
}

repositories {
    mavenCentral()
}

kotlin {
    js {
        outputModuleName = "JDER"
        nodejs()
        useEsModules()
        binaries.executable()
        compilerOptions {
            target = "es2020"
        }
    }
    sourceSets {
        jsMain.dependencies {
            implementation(libs.bundles.worker)
        }
    }
}

tasks.register<Sync>("webApp") {
    from(tasks.named("jsProductionExecutableCompileSync"))
    into(rootProject.file("build/worker"))
}
