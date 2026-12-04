package com.elormes.eliosgl.model

import android.graphics.drawable.Drawable

enum class ConsoleDestination(
    val title: String,
    val subtitle: String? = null
) {
    HOME("Home"),
    GAME_LIBRARY("Game Library"),
    TAPTAP("TapTap", "Discover More Games"),
    TERMUX("Termux", "Terminal Access"),
    SETTINGS("Settings", "Customize Your Console"),
    AVATAR_PICKER("Avatar Setup", "Choose Your Console Identity")
}

enum class GameCategory(val label: String) {
    ALL("All Games"),
    ACTION_RPG("Action & RPG"),
    SHOOTER_BATTLE("Shooter & Battle"),
    SANDBOX_SURVIVAL("Sandbox & Survival"),
    PARTY_ARCADE("Party & Arcade")
}

data class InstalledGame(
    val packageName: String,
    val label: String,
    val icon: Drawable?,
    val category: GameCategory,
    val isExplicitGameCategory: Boolean
)

data class SystemTelemetry(
    val availableStorageGb: Float,
    val totalStorageGb: Float,
    val usedRamGb: Float,
    val totalRamGb: Float,
    val performanceLabel: String,
    val isHealthy: Boolean
)

data class PresetAvatar(
    val id: String,
    val name: String,
    val styleTag: String,
    val primaryHex: Long,
    val secondaryHex: Long,
    val glyph: String
)

data class LauncherPrefs(
    val avatarPresetId: String = "anime_volt",
    val customAvatarPath: String? = null,
    val profileName: String = "Player One",
    val wallpaperStyle: String = "neon_grid",
    val accentTheme: String = "neon_blue",
    val includeHeuristicGames: Boolean = true,
    val showSystemBannerTip: Boolean = true,
    val setupCompleted: Boolean = false
)
