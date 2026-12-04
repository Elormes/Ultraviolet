package com.elormes.eliosgl

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.elormes.eliosgl.data.GameLibraryManager
import com.elormes.eliosgl.data.PrefsRepository
import com.elormes.eliosgl.data.SystemInfoProvider
import com.elormes.eliosgl.model.ConsoleDestination
import com.elormes.eliosgl.ui.components.ConsoleSidebarRail
import com.elormes.eliosgl.ui.screens.AvatarCustomizationScreen
import com.elormes.eliosgl.ui.screens.CompanionHubScreen
import com.elormes.eliosgl.ui.screens.ConsoleBackdrop
import com.elormes.eliosgl.ui.screens.ConsoleHomeScreen
import com.elormes.eliosgl.ui.screens.ConsoleSettingsScreen
import com.elormes.eliosgl.ui.screens.GameLibraryScreen
import com.elormes.eliosgl.ui.theme.EliOSTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val prefsRepo = PrefsRepository(applicationContext)

        setContent {
            EliOSLauncherApp(prefsRepo = prefsRepo)
        }
    }
}

@Composable
private fun EliOSLauncherApp(prefsRepo: PrefsRepository) {
    val context = LocalContext.current
    var prefs by remember { mutableStateOf(prefsRepo.loadPrefs()) }
    var destination by remember { mutableStateOf(ConsoleDestination.HOME) }
    var telemetry by remember { mutableStateOf(SystemInfoProvider.readTelemetry(context)) }
    var games by remember {
        mutableStateOf(GameLibraryManager.scanInstalledGames(context, prefs.includeHeuristicGames))
    }

    LaunchedEffect(prefs.includeHeuristicGames, destination) {
        games = GameLibraryManager.scanInstalledGames(context, prefs.includeHeuristicGames)
        telemetry = SystemInfoProvider.readTelemetry(context)
        while (true) {
            delay(15_000L)
            telemetry = SystemInfoProvider.readTelemetry(context)
        }
    }

    val galleryPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            val savedPath = prefsRepo.importAvatarFromUri(uri)
            if (savedPath != null) {
                val updated = prefs.copy(customAvatarPath = savedPath, setupCompleted = true)
                prefs = updated
                prefsRepo.savePrefs(updated)
                Toast.makeText(context, "Custom avatar saved", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Could not load selected image", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun persist(newPrefs: com.elormes.eliosgl.model.LauncherPrefs) {
        prefs = newPrefs
        prefsRepo.savePrefs(newPrefs)
    }

    BackHandler(enabled = destination != ConsoleDestination.HOME) {
        destination = ConsoleDestination.HOME
    }

    EliOSTheme(accentMode = prefs.accentTheme) {
        Box(modifier = Modifier.fillMaxSize()) {
            ConsoleBackdrop(
                wallpaperStyle = prefs.wallpaperStyle,
                modifier = Modifier.fillMaxSize()
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) {
                ConsoleSidebarRail(
                    selectedDestination = destination,
                    prefs = prefs,
                    onSelectDestination = { destination = it },
                    onSwitchToPhone = { GameLibraryManager.switchToPhoneLauncher(context) }
                )

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    when (destination) {
                        ConsoleDestination.HOME -> ConsoleHomeScreen(
                            prefs = prefs,
                            telemetry = telemetry,
                            games = games,
                            onNavigate = { destination = it },
                            onLaunchGame = { game ->
                                if (!GameLibraryManager.launchPackage(context, game.packageName)) {
                                    Toast.makeText(context, "Unable to launch ${game.label}", Toast.LENGTH_SHORT).show()
                                }
                            },
                            onLaunchTapTap = {
                                if (!GameLibraryManager.launchTapTap(context)) {
                                    destination = ConsoleDestination.TAPTAP
                                }
                            },
                            onLaunchTermux = {
                                if (!GameLibraryManager.launchTermux(context)) {
                                    destination = ConsoleDestination.TERMUX
                                }
                            },
                            onSwitchToPhone = { GameLibraryManager.switchToPhoneLauncher(context) }
                        )

                        ConsoleDestination.GAME_LIBRARY -> GameLibraryScreen(
                            games = games,
                            onBack = { destination = ConsoleDestination.HOME },
                            onRescan = {
                                games = GameLibraryManager.scanInstalledGames(
                                    context,
                                    prefs.includeHeuristicGames
                                )
                                Toast.makeText(context, "Game library refreshed", Toast.LENGTH_SHORT).show()
                            },
                            onLaunchGame = { game ->
                                if (!GameLibraryManager.launchPackage(context, game.packageName)) {
                                    Toast.makeText(context, "Unable to launch ${game.label}", Toast.LENGTH_SHORT).show()
                                }
                            }
                        )

                        ConsoleDestination.AVATAR_PICKER -> AvatarCustomizationScreen(
                            prefs = prefs,
                            onBack = { destination = ConsoleDestination.HOME },
                            onProfileNameChange = { name -> persist(prefs.copy(profileName = name)) },
                            onSelectPreset = { presetId ->
                                prefsRepo.clearCustomAvatar()
                                persist(
                                    prefs.copy(
                                        avatarPresetId = presetId,
                                        customAvatarPath = null,
                                        setupCompleted = true
                                    )
                                )
                            },
                            onPickGalleryImage = { galleryPicker.launch("image/*") },
                            onCompleteSetup = {
                                persist(prefs.copy(setupCompleted = true))
                                destination = ConsoleDestination.HOME
                            }
                        )

                        ConsoleDestination.TAPTAP -> {
                            val installed = GameLibraryManager.isPackageInstalled(context, "com.taptap") ||
                                GameLibraryManager.isPackageInstalled(context, "com.taptap.global")
                            CompanionHubScreen(
                                title = "TapTap Discovery",
                                subtitle = "Launch TapTap or browse game discovery",
                                isInstalled = installed,
                                primaryActionLabel = if (installed) "Launch TapTap" else "Open TapTap Web",
                                secondaryActionLabel = if (installed) "Open TapTap Web" else null,
                                honestNote = "Games launched from TapTap run as standard Android apps on your device rather than isolated virtual containers. If TapTap isn't installed yet, you can open TapTap in your browser to download or browse games.",
                                onBack = { destination = ConsoleDestination.HOME },
                                onPrimaryAction = {
                                    if (installed) {
                                        GameLibraryManager.launchTapTap(context)
                                    } else {
                                        GameLibraryManager.openTapTapWebDiscovery(context)
                                    }
                                },
                                onSecondaryAction = if (installed) {
                                    { GameLibraryManager.openTapTapWebDiscovery(context) }
                                } else {
                                    null
                                }
                            )
                        }

                        ConsoleDestination.TERMUX -> {
                            val installed = GameLibraryManager.isPackageInstalled(context, "com.termux")
                            CompanionHubScreen(
                                title = "Termux Console Shortcut",
                                subtitle = "Direct terminal access without turning EliOS GL into a terminal",
                                isInstalled = installed,
                                primaryActionLabel = if (installed) "Launch Termux" else "Termux Not Installed",
                                honestNote = if (installed) {
                                    "Termux is installed on this device. Tap Launch Termux to open your terminal environment directly."
                                } else {
                                    "Termux (com.termux) was not found on this device. Install Termux first to launch it directly from EliOS GL."
                                },
                                onBack = { destination = ConsoleDestination.HOME },
                                onPrimaryAction = {
                                    if (installed) {
                                        GameLibraryManager.launchTermux(context)
                                    } else {
                                        Toast.makeText(context, "Termux is not installed", Toast.LENGTH_SHORT).show()
                                    }
                                },
                                isTerminalHub = true
                            )
                        }

                        ConsoleDestination.SETTINGS -> ConsoleSettingsScreen(
                            prefs = prefs,
                            onBack = { destination = ConsoleDestination.HOME },
                            onUpdatePrefs = { persist(it) },
                            onOpenAvatarSetup = { destination = ConsoleDestination.AVATAR_PICKER },
                            onSwitchToPhone = { GameLibraryManager.switchToPhoneLauncher(context) }
                        )
                    }
                }
            }
        }
    }
}
