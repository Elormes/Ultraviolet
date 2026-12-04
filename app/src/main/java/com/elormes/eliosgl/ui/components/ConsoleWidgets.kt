package com.elormes.eliosgl.ui.components

import android.graphics.BitmapFactory
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elormes.eliosgl.data.PresetAvatars
import com.elormes.eliosgl.model.ConsoleDestination
import com.elormes.eliosgl.model.InstalledGame
import com.elormes.eliosgl.model.LauncherPrefs
import com.elormes.eliosgl.model.SystemTelemetry
import com.elormes.eliosgl.ui.theme.BorderGlow
import com.elormes.eliosgl.ui.theme.CardSlate
import com.elormes.eliosgl.ui.theme.CyberPurple
import com.elormes.eliosgl.ui.theme.DeepConsoleSurface
import com.elormes.eliosgl.ui.theme.ElectricCyan
import com.elormes.eliosgl.ui.theme.ElevatedCard
import com.elormes.eliosgl.ui.theme.EmeraldStatus
import com.elormes.eliosgl.ui.theme.NeonBlue
import com.elormes.eliosgl.ui.theme.TextMuted
import com.elormes.eliosgl.ui.theme.TextPrimary
import com.elormes.eliosgl.ui.theme.TextSecondary
import com.elormes.eliosgl.ui.theme.VoidNavy
import java.io.File
import java.util.Locale

@Composable
fun EliOSBrandMark(
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Canvas(modifier = Modifier.size(if (compact) 38.dp else 46.dp)) {
            val w = size.width
            val h = size.height
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(NeonBlue.copy(alpha = 0.42f), Color.Transparent),
                    center = Offset(w * 0.5f, h * 0.5f),
                    radius = w * 0.52f
                )
            )
            val bodyPath = Path().apply {
                moveTo(w * 0.16f, h * 0.62f)
                quadraticTo(w * 0.18f, h * 0.34f, w * 0.34f, h * 0.34f)
                lineTo(w * 0.66f, h * 0.34f)
                quadraticTo(w * 0.82f, h * 0.34f, w * 0.84f, h * 0.62f)
                lineTo(w * 0.88f, h * 0.78f)
                quadraticTo(w * 0.89f, h * 0.85f, w * 0.80f, h * 0.82f)
                lineTo(w * 0.65f, h * 0.72f)
                lineTo(w * 0.35f, h * 0.72f)
                lineTo(w * 0.20f, h * 0.82f)
                quadraticTo(w * 0.11f, h * 0.85f, w * 0.12f, h * 0.78f)
                close()
            }
            drawPath(
                path = bodyPath,
                brush = Brush.linearGradient(
                    colors = listOf(ElectricCyan, NeonBlue, CyberPurple),
                    start = Offset(0f, h * 0.3f),
                    end = Offset(w, h * 0.85f)
                )
            )
            drawCircle(
                color = VoidNavy,
                radius = w * 0.045f,
                center = Offset(w * 0.34f, h * 0.53f)
            )
            drawCircle(
                color = VoidNavy,
                radius = w * 0.045f,
                center = Offset(w * 0.68f, h * 0.50f)
            )
            drawCircle(
                color = VoidNavy,
                radius = w * 0.045f,
                center = Offset(w * 0.75f, h * 0.57f)
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        Column {
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        SpanStyle(
                            color = TextPrimary,
                            fontWeight = FontWeight.Black,
                            fontStyle = FontStyle.Italic
                        )
                    ) {
                        append("EliOS ")
                    }
                    withStyle(
                        SpanStyle(
                            color = CyberPurple,
                            fontWeight = FontWeight.Black,
                            fontStyle = FontStyle.Italic
                        )
                    ) {
                        append("GL")
                    }
                },
                fontSize = if (compact) 20.sp else 24.sp,
                lineHeight = if (compact) 22.sp else 26.sp
            )
            if (!compact) {
                Text(
                    text = "Play · Explore · Enjoy",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
fun UserAvatarBadge(
    prefs: LauncherPrefs,
    size: Dp = 40.dp,
    onClick: (() -> Unit)? = null
) {
    val preset = PresetAvatars.findById(prefs.avatarPresetId)
    val customBitmap = remember(prefs.customAvatarPath) {
        prefs.customAvatarPath?.let { path ->
            val file = File(path)
            if (file.exists()) BitmapFactory.decodeFile(file.absolutePath) else null
        }
    }

    Surface(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        shape = CircleShape,
        color = ElevatedCard,
        border = BorderStroke(
            width = 1.5.dp,
            brush = Brush.linearGradient(listOf(ElectricCyan, CyberPurple))
        )
    ) {
        if (customBitmap != null) {
            Image(
                bitmap = customBitmap.asImageBitmap(),
                contentDescription = "${prefs.profileName} avatar",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(preset.primaryHex).copy(alpha = 0.35f),
                                Color(preset.secondaryHex).copy(alpha = 0.45f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = preset.glyph,
                    fontSize = (size.value * 0.46f).sp,
                    color = TextPrimary
                )
            }
        }
    }
}

@Composable
fun ConsoleSidebarRail(
    selectedDestination: ConsoleDestination,
    prefs: LauncherPrefs,
    onSelectDestination: (ConsoleDestination) -> Unit,
    onSwitchToPhone: () -> Unit,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val railWidth = if (configuration.screenWidthDp < 600) 152.dp else 196.dp

    Column(
        modifier = modifier
            .width(railWidth)
            .fillMaxHeight()
            .background(DeepConsoleSurface.copy(alpha = 0.94f))
            .border(width = 0.5.dp, color = BorderGlow.copy(alpha = 0.45f))
            .padding(horizontal = 10.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                UserAvatarBadge(
                    prefs = prefs,
                    size = 34.dp,
                    onClick = { onSelectDestination(ConsoleDestination.AVATAR_PICKER) }
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp)
                        .clickable { onSelectDestination(ConsoleDestination.AVATAR_PICKER) }
                ) {
                    Text(
                        text = prefs.profileName,
                        style = MaterialTheme.typography.labelLarge,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Edit Avatar",
                        style = MaterialTheme.typography.labelSmall,
                        color = ElectricCyan
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            SidebarNavTile(
                label = "Home",
                subtitle = null,
                icon = Icons.Filled.Home,
                selected = selectedDestination == ConsoleDestination.HOME,
                onClick = { onSelectDestination(ConsoleDestination.HOME) }
            )
            SidebarNavTile(
                label = "Game Library",
                subtitle = null,
                icon = Icons.Filled.SportsEsports,
                selected = selectedDestination == ConsoleDestination.GAME_LIBRARY,
                onClick = { onSelectDestination(ConsoleDestination.GAME_LIBRARY) }
            )
            SidebarNavTile(
                label = "TapTap",
                subtitle = "Discover More Games",
                icon = Icons.Rounded.ShoppingBag,
                selected = selectedDestination == ConsoleDestination.TAPTAP,
                onClick = { onSelectDestination(ConsoleDestination.TAPTAP) }
            )
            SidebarNavTile(
                label = "Termux",
                subtitle = "Terminal Access",
                icon = Icons.Filled.Terminal,
                selected = selectedDestination == ConsoleDestination.TERMUX,
                onClick = { onSelectDestination(ConsoleDestination.TERMUX) }
            )
            SidebarNavTile(
                label = "Settings",
                subtitle = "Customize Your Console",
                icon = Icons.Filled.Settings,
                selected = selectedDestination == ConsoleDestination.SETTINGS,
                onClick = { onSelectDestination(ConsoleDestination.SETTINGS) }
            )
            SidebarNavTile(
                label = "Switch to Phone",
                subtitle = "Back to Android",
                icon = Icons.Filled.Smartphone,
                selected = false,
                onClick = onSwitchToPhone
            )
        }

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onSelectDestination(ConsoleDestination.SETTINGS) },
            shape = RoundedCornerShape(14.dp),
            color = CardSlate.copy(alpha = 0.9f),
            border = BorderStroke(1.dp, CyberPurple.copy(alpha = 0.6f))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "👑", fontSize = 18.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "EliOS GL",
                        style = MaterialTheme.typography.titleMedium.copy(fontStyle = FontStyle.Italic),
                        color = Color(0xFFFACC15)
                    )
                    Text(
                        text = "v1.0.0",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun SidebarNavTile(
    label: String,
    subtitle: String?,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    val bgBrush = if (selected) {
        Brush.horizontalGradient(
            colors = listOf(
                NeonBlue.copy(alpha = 0.28f),
                CyberPurple.copy(alpha = 0.14f)
            )
        )
    } else {
        Brush.horizontalGradient(colors = listOf(Color.Transparent, Color.Transparent))
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(bgBrush)
            .then(
                if (selected) {
                    Modifier.border(1.dp, ElectricCyan.copy(alpha = 0.85f), RoundedCornerShape(12.dp))
                } else {
                    Modifier
                }
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 9.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (selected) TextPrimary else TextSecondary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (selected) TextPrimary else TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun WelcomeHeroBanner(
    onGetStarted: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = CardSlate,
        border = BorderStroke(
            1.2.dp,
            Brush.linearGradient(listOf(NeonBlue.copy(alpha = 0.8f), CyberPurple.copy(alpha = 0.8f)))
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF0A1428),
                            Color(0xFF132247),
                            Color(0xFF281852)
                        )
                    )
                )
        ) {
            Canvas(modifier = Modifier.matchParentSize()) {
                val w = size.width
                val h = size.height
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(ElectricCyan.copy(alpha = 0.34f), Color.Transparent),
                        center = Offset(w * 0.74f, h * 0.42f),
                        radius = h * 0.85f
                    )
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(CyberPurple.copy(alpha = 0.36f), Color.Transparent),
                        center = Offset(w * 0.90f, h * 0.65f),
                        radius = h * 0.75f
                    )
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1.35f)
                ) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color(0xFF3B1D7A).copy(alpha = 0.85f),
                        border = BorderStroke(1.dp, CyberPurple.copy(alpha = 0.7f))
                    ) {
                        Text(
                            text = "PLAY BIGGER",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE9D5FF),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = buildAnnotatedString {
                            withStyle(
                                SpanStyle(
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Black,
                                    fontStyle = FontStyle.Italic
                                )
                            ) {
                                append("EliOS ")
                            }
                            withStyle(
                                SpanStyle(
                                    color = CyberPurple,
                                    fontWeight = FontWeight.Black,
                                    fontStyle = FontStyle.Italic
                                )
                            ) {
                                append("GL")
                            }
                        },
                        fontSize = 28.sp,
                        lineHeight = 32.sp
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Your Ultimate Gaming Console on Android 🎮",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = onGetStarted,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF5B3DF5),
                            contentColor = TextPrimary
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Get Started",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Anime-inspired console artwork frame
                Surface(
                    modifier = Modifier
                        .weight(0.95f)
                        .height(152.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFF091224),
                    border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.55f))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val w = size.width
                            val h = size.height
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(ElectricCyan.copy(alpha = 0.45f), Color.Transparent),
                                    center = Offset(w * 0.5f, h * 0.42f),
                                    radius = w * 0.55f
                                )
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "⚡",
                                fontSize = 36.sp,
                                color = ElectricCyan
                            )
                            Text(
                                text = "ANIME CONSOLE",
                                style = MaterialTheme.typography.labelLarge,
                                color = TextPrimary
                            )
                            Text(
                                text = "Tap avatar to customize",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SystemInfoCard(
    telemetry: SystemTelemetry,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = CardSlate.copy(alpha = 0.94f),
        border = BorderStroke(1.dp, BorderGlow.copy(alpha = 0.75f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Bolt,
                    contentDescription = null,
                    tint = NeonBlue,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "System Info",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
            }

            val storageUsed = (telemetry.totalStorageGb - telemetry.availableStorageGb)
                .coerceIn(0f, telemetry.totalStorageGb)
            val storageFraction = if (telemetry.totalStorageGb > 0f) {
                (storageUsed / telemetry.totalStorageGb).coerceIn(0.05f, 1f)
            } else {
                0.35f
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Storage Free",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Text(
                        text = String.format(
                            Locale.US,
                            "%.1f GB / %.0f GB",
                            telemetry.availableStorageGb,
                            telemetry.totalStorageGb
                        ),
                        style = MaterialTheme.typography.labelLarge,
                        color = TextPrimary
                    )
                }
                ConsoleProgressBar(
                    fraction = storageFraction,
                    gradientColors = listOf(NeonBlue, ElectricCyan)
                )
            }

            val ramFraction = if (telemetry.totalRamGb > 0f) {
                (telemetry.usedRamGb / telemetry.totalRamGb).coerceIn(0.05f, 1f)
            } else {
                0.5f
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "RAM",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Text(
                        text = String.format(
                            Locale.US,
                            "%.1f GB / %.0f GB",
                            telemetry.usedRamGb,
                            telemetry.totalRamGb
                        ),
                        style = MaterialTheme.typography.labelLarge,
                        color = TextPrimary
                    )
                }
                ConsoleProgressBar(
                    fraction = ramFraction,
                    gradientColors = listOf(CyberPurple, NeonBlue)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Bolt,
                        contentDescription = null,
                        tint = Color(0xFFFACC15),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Performance",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = telemetry.performanceLabel,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (telemetry.isHealthy) EmeraldStatus else Color(0xFFFACC15)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = if (telemetry.isHealthy) EmeraldStatus else Color(0xFFFACC15),
                        modifier = Modifier.size(15.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ConsoleProgressBar(
    fraction: Float,
    gradientColors: List<Color>
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(8.dp)
            .clip(CircleShape)
            .background(Color(0xFF1E293B))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(fraction)
                .fillMaxHeight()
                .clip(CircleShape)
                .background(Brush.horizontalGradient(gradientColors))
        )
    }
}

@Composable
fun MyGamesSection(
    games: List<InstalledGame>,
    onSeeAll: () -> Unit,
    onLaunchGame: (InstalledGame) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.SportsEsports,
                    contentDescription = null,
                    tint = CyberPurple,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "My Games",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
            }

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onSeeAll)
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "See All",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "See All Games",
                    tint = TextSecondary,
                    modifier = Modifier.size(15.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (games.isEmpty()) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = CardSlate,
                border = BorderStroke(1.dp, BorderGlow.copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "No games detected yet",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "Install games via TapTap or open Game Library to rescan.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Button(
                        onClick = onSeeAll,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NeonBlue.copy(alpha = 0.25f))
                    ) {
                        Text("Open Library", color = TextPrimary)
                    }
                }
            }
        } else {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 2.dp)
            ) {
                items(games.take(8), key = { it.packageName }) { game ->
                    GamePosterCard(
                        game = game,
                        onClick = { onLaunchGame(game) }
                    )
                }
            }
        }
    }
}

@Composable
fun GamePosterCard(
    game: InstalledGame,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .width(114.dp)
            .height(126.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = ElevatedCard,
        border = BorderStroke(1.dp, BorderGlow.copy(alpha = 0.75f))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            val bitmap = remember(game.icon) {
                game.icon?.let { drawable ->
                    val width = drawable.intrinsicWidth.takeIf { it > 0 } ?: 128
                    val height = drawable.intrinsicHeight.takeIf { it > 0 } ?: 128
                    val bmp = android.graphics.Bitmap.createBitmap(
                        width,
                        height,
                        android.graphics.Bitmap.Config.ARGB_8888
                    )
                    val canvas = android.graphics.Canvas(bmp)
                    drawable.setBounds(0, 0, canvas.width, canvas.height)
                    drawable.draw(canvas)
                    bmp.asImageBitmap()
                }
            }

            if (bitmap != null) {
                Image(
                    bitmap = bitmap,
                    contentDescription = game.label,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Brush.verticalGradient(listOf(NeonBlue, CyberPurple))),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = game.label.take(1).uppercase(Locale.ROOT),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color(0xFF060A13).copy(alpha = 0.45f),
                                Color(0xFF060A13).copy(alpha = 0.92f)
                            ),
                            startY = 40f
                        )
                    )
            )

            Text(
                text = game.label,
                style = MaterialTheme.typography.labelLarge,
                color = TextPrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 8.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
fun QuickLaunchRow(
    onOpenLibrary: () -> Unit,
    onOpenTapTap: () -> Unit,
    onOpenTermux: () -> Unit,
    onOpenSettings: () -> Unit,
    onSwitchToPhone: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Filled.Bolt,
                contentDescription = null,
                tint = CyberPurple,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Quick Launch",
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(horizontal = 2.dp)
        ) {
            item {
                QuickLaunchTile(
                    label = "Game Library",
                    icon = Icons.Filled.SportsEsports,
                    accent = NeonBlue,
                    highlighted = false,
                    onClick = onOpenLibrary
                )
            }
            item {
                QuickLaunchTile(
                    label = "TapTap",
                    icon = Icons.Rounded.ShoppingBag,
                    accent = ElectricCyan,
                    highlighted = false,
                    onClick = onOpenTapTap
                )
            }
            item {
                QuickLaunchTile(
                    label = "Termux",
                    icon = Icons.Filled.Terminal,
                    accent = TextPrimary,
                    highlighted = false,
                    onClick = onOpenTermux
                )
            }
            item {
                QuickLaunchTile(
                    label = "Settings",
                    icon = Icons.Filled.Settings,
                    accent = TextSecondary,
                    highlighted = false,
                    onClick = onOpenSettings
                )
            }
            item {
                QuickLaunchTile(
                    label = "Switch to Phone",
                    icon = Icons.Filled.Smartphone,
                    accent = ElectricCyan,
                    highlighted = true,
                    onClick = onSwitchToPhone
                )
            }
        }
    }
}

@Composable
private fun QuickLaunchTile(
    label: String,
    icon: ImageVector,
    accent: Color,
    highlighted: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(126.dp)
            .height(92.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = if (highlighted) Color(0xFF10284C) else CardSlate.copy(alpha = 0.92f),
        border = BorderStroke(
            width = if (highlighted) 1.5.dp else 1.dp,
            color = if (highlighted) ElectricCyan else BorderGlow.copy(alpha = 0.7f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = accent,
                modifier = Modifier.size(26.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
        }
    }
}
