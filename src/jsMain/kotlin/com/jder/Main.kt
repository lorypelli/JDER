package com.jder

import androidx.compose.runtime.Composable
import androidx.compose.runtime.InternalComposeApi
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.UnresolvedSymbolsRegistry
import androidx.compose.ui.text.platform.WebUnresolvedSymbolsRegistry
import androidx.compose.ui.window.ComposeViewport
import com.jder.domain.model.DiagramType
import com.jder.strings.AppStrings
import com.jder.ui.components.DiagramMenuHost
import com.jder.ui.components.Toasts
import com.jder.ui.components.fontRevision
import com.jder.ui.screens.AppShell
import com.jder.ui.screens.DiagramWorkspace
import com.jder.ui.screens.restoreAutoSaves
import com.jder.ui.theme.AppFont
import com.jder.ui.theme.ThemeState
import com.jder.web.BrowserWindow
import com.jder.web.focusApp
import com.jder.web.hideLoading
import com.jder.web.onPageHidden
import com.jder.web.sharedReady
import com.jder.web.syncPalette
import com.jder.web.warnBeforeUnload
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.await

@OptIn(InternalComposeApi::class)
private val fontListener =
    object : UnresolvedSymbolsRegistry.Listener {
        override fun onNewFontInstalled() {
            fontRevision.intValue++
        }
    }

suspend fun main() {
    sharedReady.await()
    startApp()
}

@OptIn(InternalComposeApi::class)
private fun startApp() {
    WebUnresolvedSymbolsRegistry.addListener(fontListener)
    val workspace = DiagramWorkspace()
    val menuHost = DiagramMenuHost()
    restoreAutoSaves(workspace)
    onPageHidden { menuHost.flushAutoSave() }
    warnBeforeUnload {
        menuHost.flushAutoSave()
        workspace.hasUnsavedChanges
    }
    ComposeViewport("app") {
        var isFontLoaded by remember { mutableStateOf(false) }
        LaunchedEffect(Unit) {
            try {
                AppFont.load()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) {
                Toasts.error(AppStrings.FONT_LOAD_FAILED, e)
            }
            isFontLoaded = true
        }
        if (isFontLoaded) {
            WebApp(workspace, menuHost)
        }
    }
}

@Composable
private fun WebApp(workspace: DiagramWorkspace, menuHost: DiagramMenuHost) {
    val themeState = remember { ThemeState() }
    val browserWindow = remember { BrowserWindow() }
    var currentType by remember { mutableStateOf<DiagramType?>(null) }
    LaunchedEffect(Unit) {
        hideLoading()
        focusApp()
    }
    LaunchedEffect(themeState.isDarkTheme, themeState.selectedPalette) { syncPalette() }
    AppShell(
        workspace = workspace,
        themeState = themeState,
        menuHost = menuHost,
        window = browserWindow,
        currentType = currentType,
        onTypeChange = { currentType = it },
    )
}
