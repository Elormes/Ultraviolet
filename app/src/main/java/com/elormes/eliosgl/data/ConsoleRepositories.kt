package com.elormes.eliosgl.data

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.os.StatFs
import com.elormes.eliosgl.model.GameCategory
import com.elormes.eliosgl.model.InstalledGame
import com.elormes.eliosgl.model.LauncherPrefs
import com.elormes.eliosgl.model.PresetAvatar
import com.elormes.eliosgl.model.SystemTelemetry
import java.io.File
import java.io.FileOutputStream
import java.util.Locale

object PresetAvatars {
    val items: List<PresetAvatar> = listOf(
        PresetAvatar(
            id = "anime_volt",
            name = "Volt Striker",
            styleTag = "Anime",
            primaryHex = 0xFF38BDF8,
            secondaryHex = 0xFFA855F7,
            glyph = "⚡"
        ),
        PresetAvatar(
            id = "cyber_visor",
            name = "Cyber Ronin",
            styleTag = "Futuristic",
            primaryHex = 0xFF22D3EE,
            secondaryHex = 0xFF2563EB,
            glyph = "◈"
        ),
        PresetAvatar(
            id = "pad_master",
            name = "Pad Commander",
            styleTag = "Gaming",
            primaryHex = 0xFFA855F7,
            secondaryHex = 0xFF38BDF8,
            glyph = "🎮"
        ),
        PresetAvatar(
            id = "nebula_core",
            name = "Nebula Core",
            styleTag = "Abstract",
            primaryHex = 0xFF7C3AED,
            secondaryHex = 0xFF22D3EE,
            glyph = "✦"
        ),
        PresetAvatar(
            id = "phantom_ace",
            name = "Phantom Ace",
            styleTag = "Anime",
            primaryHex = 0xFF60A5FA,
            secondaryHex = 0xFFC084FC,
            glyph = "❖"
        ),
        PresetAvatar(
            id = "pulse_matrix",
            name = "Pulse Prism",
            styleTag = "Abstract",
            primaryHex = 0xFF06B6D4,
            secondaryHex = 0xFF9333EA,
            glyph = "⬡"
        )
    )

    fun findById(id: String): PresetAvatar =
        items.firstOrNull { it.id == id } ?: items.first()
}

class PrefsRepository(private val context: Context) {
    private val prefs = context.getSharedPreferences("elios_gl_prefs", Context.MODE_PRIVATE)
    private val avatarFile = File(context.filesDir, "custom_avatar.png")

    fun loadPrefs(): LauncherPrefs {
        val savedCustomPath = prefs.getString("custom_avatar_path", null)
        val validCustomPath = if (savedCustomPath != null && File(savedCustomPath).exists()) {
            savedCustomPath
        } else {
            null
        }
        return LauncherPrefs(
            avatarPresetId = prefs.getString("avatar_preset_id", "anime_volt") ?: "anime_volt",
            customAvatarPath = validCustomPath,
            profileName = prefs.getString("profile_name", "Player One") ?: "Player One",
            wallpaperStyle = prefs.getString("wallpaper_style", "neon_grid") ?: "neon_grid",
            accentTheme = prefs.getString("accent_theme", "neon_blue") ?: "neon_blue",
            includeHeuristicGames = prefs.getBoolean("include_heuristic_games", true),
            showSystemBannerTip = prefs.getBoolean("show_system_banner_tip", true),
            setupCompleted = prefs.getBoolean("setup_completed", false)
        )
    }

    fun savePrefs(state: LauncherPrefs) {
        prefs.edit()
            .putString("avatar_preset_id", state.avatarPresetId)
            .putString("custom_avatar_path", state.customAvatarPath)
            .putString("profile_name", state.profileName)
            .putString("wallpaper_style", state.wallpaperStyle)
            .putString("accent_theme", state.accentTheme)
            .putBoolean("include_heuristic_games", state.includeHeuristicGames)
            .putBoolean("show_system_banner_tip", state.showSystemBannerTip)
            .putBoolean("setup_completed", state.setupCompleted)
            .apply()
    }

    fun importAvatarFromUri(uri: Uri): String? {
        return try {
            context.contentResolver.openInputStream(uri)?.use { input ->
                val decoded = BitmapFactory.decodeStream(input) ?: return null
                val scaled = Bitmap.createScaledBitmap(decoded, 256, 256, true)
                FileOutputStream(avatarFile).use { out ->
                    scaled.compress(Bitmap.CompressFormat.PNG, 92, out)
                }
                if (scaled !== decoded) decoded.recycle()
                avatarFile.absolutePath
            }
        } catch (_: Exception) {
            null
        }
    }

    fun clearCustomAvatar() {
        if (avatarFile.exists()) {
            avatarFile.delete()
        }
    }
}

object SystemInfoProvider {
    fun readTelemetry(context: Context): SystemTelemetry {
        val statFs = StatFs(Environment.getDataDirectory().path)
        val totalBytes = statFs.totalBytes.toDouble()
        val availBytes = statFs.availableBytes.toDouble()
        val totalGb = (totalBytes / (1024.0 * 1024.0 * 1024.0)).toFloat().coerceAtLeast(1f)
        val freeGb = (availBytes / (1024.0 * 1024.0 * 1024.0)).toFloat().coerceAtLeast(0f)

        val actManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memInfo = ActivityManager.MemoryInfo()
        actManager.getMemoryInfo(memInfo)

        val totalRamGb = (memInfo.totalMem.toDouble() / (1024.0 * 1024.0 * 1024.0))
            .toFloat()
            .coerceAtLeast(1f)
        val freeRamGb = (memInfo.availMem.toDouble() / (1024.0 * 1024.0 * 1024.0))
            .toFloat()
            .coerceAtLeast(0f)
        val usedRamGb = (totalRamGb - freeRamGb).coerceIn(0f, totalRamGb)

        val ramRatio = if (totalRamGb > 0f) usedRamGb / totalRamGb else 0f
        val isHealthy = !memInfo.lowMemory && ramRatio < 0.85f
        val label = when {
            memInfo.lowMemory || ramRatio >= 0.88f -> "Busy"
            ramRatio >= 0.72f -> "Steady"
            else -> "Great"
        }

        return SystemTelemetry(
            availableStorageGb = freeGb,
            totalStorageGb = totalGb,
            usedRamGb = usedRamGb,
            totalRamGb = totalRamGb,
            performanceLabel = label,
            isHealthy = isHealthy
        )
    }
}

object GameLibraryManager {
    private val gameKeywordHints = listOf(
        "genshin", "honkai", "star rail", "zenless", "fortnite", "minecraft",
        "roblox", "call of duty", "codm", "stumble", "pubg", "free fire",
        "mobile legends", "wild rift", "asphalt", "fc mobile", "fifa",
        "efootball", "brawl stars", "clash royale", "clash of clans",
        "wuthering", "tower of fantasy", "diablo immortal", "arena breakout",
        "terraria", "stardew", "dead cells", "limbo", "hollow", "emulator",
        "ppsspp", "dolphin", "retroarch", "aethersx2", "nethersx2", "duckstation"
    )

    fun scanInstalledGames(
        context: Context,
        includeHeuristicGames: Boolean
    ): List<InstalledGame> {
        val pm = context.packageManager
        val mainIntent = Intent(Intent.ACTION_MAIN, null).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        val resolveInfos = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            pm.queryIntentActivities(mainIntent, PackageManager.ResolveInfoFlags.of(0L))
        } else {
            @Suppress("DEPRECATION")
            pm.queryIntentActivities(mainIntent, 0)
        }

        val results = mutableListOf<InstalledGame>()
        val seenPackages = HashSet<String>()

        for (info in resolveInfos) {
            val pkgName = info.activityInfo?.packageName ?: continue
            if (pkgName == context.packageName || !seenPackages.add(pkgName)) continue

            val appInfo = try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    pm.getApplicationInfo(pkgName, PackageManager.ApplicationInfoFlags.of(0L))
                } else {
                    @Suppress("DEPRECATION")
                    pm.getApplicationInfo(pkgName, 0)
                }
            } catch (_: PackageManager.NameNotFoundException) {
                null
            } ?: continue

            val isGameCategory = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                appInfo.category == ApplicationInfo.CATEGORY_GAME
            } else {
                false
            }

            @Suppress("DEPRECATION")
            val legacyGameFlag = (appInfo.flags and ApplicationInfo.FLAG_IS_GAME) != 0

            val label = info.loadLabel(pm)?.toString()?.trim().orEmpty().ifEmpty { pkgName }
            val lower = "${label.lowercase(Locale.ROOT)} ${pkgName.lowercase(Locale.ROOT)}"
            val matchesKeyword = includeHeuristicGames && gameKeywordHints.any { lower.contains(it) }

            if (isGameCategory || legacyGameFlag || matchesKeyword) {
                val icon = try {
                    info.loadIcon(pm)
                } catch (_: Exception) {
                    null
                }
                results.add(
                    InstalledGame(
                        packageName = pkgName,
                        label = label,
                        icon = icon,
                        category = classifyCategory(lower),
                        isExplicitGameCategory = isGameCategory || legacyGameFlag
                    )
                )
            }
        }

        return results.sortedWith(
            compareByDescending<InstalledGame> { it.isExplicitGameCategory }
                .thenBy { it.label.lowercase(Locale.ROOT) }
        )
    }

    private fun classifyCategory(haystack: String): GameCategory = when {
        listOf("shooter", "cod", "pubg", "fire", "combat", "battle", "apex", "valorant")
            .any { haystack.contains(it) } -> GameCategory.SHOOTER_BATTLE

        listOf("genshin", "honkai", "rail", "rpg", "quest", "fantasy", "wuthering", "zelda")
            .any { haystack.contains(it) } -> GameCategory.ACTION_RPG

        listOf("minecraft", "terraria", "craft", "survival", "sandbox", "roblox", "ark")
            .any { haystack.contains(it) } -> GameCategory.SANDBOX_SURVIVAL

        else -> GameCategory.PARTY_ARCADE
    }

    fun launchPackage(context: Context, packageName: String): Boolean {
        val launchIntent = context.packageManager.getLaunchIntentForPackage(packageName) ?: return false
        launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        return try {
            context.startActivity(launchIntent)
            true
        } catch (_: Exception) {
            false
        }
    }

    fun isPackageInstalled(context: Context, packageName: String): Boolean {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                context.packageManager.getPackageInfo(
                    packageName,
                    PackageManager.PackageInfoFlags.of(0L)
                )
            } else {
                @Suppress("DEPRECATION")
                context.packageManager.getPackageInfo(packageName, 0)
            }
            true
        } catch (_: PackageManager.NameNotFoundException) {
            false
        }
    }

    fun launchTapTap(context: Context): Boolean {
        for (pkg in listOf("com.taptap", "com.taptap.global")) {
            if (launchPackage(context, pkg)) return true
        }
        return false
    }

    fun openTapTapWebDiscovery(context: Context): Boolean {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.taptap.io/")).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return try {
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            false
        }
    }

    fun launchTermux(context: Context): Boolean = launchPackage(context, "com.termux")

    fun switchToPhoneLauncher(context: Context) {
        val homeChooser = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_HOME)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            val chooser = Intent.createChooser(homeChooser, "Switch to Android Home Launcher").apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(chooser)
        } catch (_: Exception) {
            context.startActivity(homeChooser)
        }
    }
}
