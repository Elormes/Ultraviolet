package com.elormes.eliosgl.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BatteryFull
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elormes.eliosgl.data.PresetAvatars
import com.elormes.eliosgl.model.ConsoleDestination
import com.elormes.eliosgl.model.GameCategory
import com.elormes.eliosgl.model.InstalledGame
import com.elormes.eliosgl.model.LauncherPrefs
import com.elormes.eliosgl.model.SystemTelemetry
import com.elormes.eliosgl.ui.components.EliOSBrandMark
import com.elormes.eliosgl.ui.components.GamePosterCard
import com.elormes.eliosgl.ui.components.MyGamesSection
import com.elormes.eliosgl.ui.components.QuickLaunchRow
import com.elormes.eliosgl.ui.components.SystemInfoCard
import com.elormes.eliosgl.ui.components.UserAvatarBadge
import com.elormes.eliosgl.ui.theme.BorderGlow
import com.elormes.eliosgl.ui.theme.CardSlate
import com.elormes.eliosgl.ui.theme.CyberPurple
import com.elormes.eliosgl.ui.theme.ElectricCyan
import com.elormes.eliosgl.ui.theme.NeonBlue
import com.elormes.eliosgl.ui.theme.TextPrimary
import com.elormes.eliosgl.ui.theme.TextSecondary
import com.elormes.eliosgl.ui.theme.VoidNavy
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ConsoleHomeScreen(
    prefs: LauncherPrefs,
    telemetry: SystemTelemetry,
    games: List<InstalledGame>,
    onNavigate: (ConsoleDestination) -> Unit,
    onLaunchGame: (InstalledGame) -> Unit,
    onLaunchTapTap: () -> Unit,
    onLaunchTermux: () -> Unit,
    onSwitchToPhone: () -> Unit,
    modifier: Modifier = Modifier
) {
    val clockText = remember {
        SimpleDateFormat("h:mm a", Locale.US).format(Date())
    }
    val dateText = remember {
        SimpleDateFormat("EEE, MMM d", Locale.US).format(Date())
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    EliOSBrandMark()
                    Spacer(modifier = Modifier.width(12.dp))
                    UserAvatarBadge(
                        prefs = prefs,
                        size = 38.dp,
                        onClick = { onNavigate(ConsoleDestination.AVATAR_PICKER) }
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Wifi,
                        contentDescription = "Network",
                        tint = TextPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(text = "|", color = BorderGlow)
                    Icon(
                        imageVector = Icons.Filled.BatteryFull,
                        contentDescription = "Battery",
                        tint = TextPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "87%",
                        style = MaterialTheme.typography.labelLarge,
                        color = TextPrimary
                    )
                    Text(text = "|", color = BorderGlow)
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = clockText,
                            style = MaterialTheme.typography.labelLarge,
                            color = TextPrimary
                        )
                        Text(
                            text = dateText,
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.Top
            ) {
                WelcomeHeroBanner(
                    onGetStarted = { onNavigate(ConsoleDestination.GAME_LIBRARY) },
                    modifier = Modifier.weight(1.45f)
                )
                SystemInfoCard(
                    telemetry = telemetry,
                    modifier = Modifier.weight(0.95f)
                )
            }
        }

        item {
            MyGamesSection(
                games = games,
                onSeeAll = { onNavigate(ConsoleDestination.GAME_LIBRARY) },
                onLaunchGame = onLaunchGame
            )
        }

        item {
            Box(modifier = Modifier.fillMaxWidth()) {
                QuickLaunchRow(
                    onOpenLibrary = { onNavigate(ConsoleDestination.GAME_LIBRARY) },
                    onOpenTapTap = onLaunchTapTap,
                    onOpenTermux = onLaunchTermux,
                    onOpenSettings = { onNavigate(ConsoleDestination.SETTINGS) },
                    onSwitchToPhone = onSwitchToPhone
                )
                Text(
                    text = "Game On!",
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = CyberPurple.copy(alpha = 0.7f),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 6.dp, bottom = 2.dp)
                )
            }
        }
    }
}

@Composable
fun GameLibraryScreen(
    games: List<InstalledGame>,
    onBack: () -> Unit,
    onRescan: () -> Unit,
    onLaunchGame: (InstalledGame) -> Unit,
    modifier: Modifier = Modifier
) {
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(GameCategory.ALL) }

    val filteredGames = remember(games, query, selectedCategory) {
        games.filter { game ->
            val matchesCat = selectedCategory == GameCategory.ALL || game.category == selectedCategory
            val matchesQuery = query.isBlank() ||
                game.label.contains(query, ignoreCase = true) ||
                game.packageName.contains(query, ignoreCase = true)
            matchesCat && matchesQuery
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = TextPrimary
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                Column {
                    Text(
                        text = "Game Library",
                        style = MaterialTheme.typography.headlineMedium,
                        color = TextPrimary
                    )
                    Text(
                        text = "${filteredGames.size} detected games · Separate from phone apps",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ElectricCyan
                    )
                }
            }

            OutlinedButton(
                onClick = onRescan,
                border = BorderStroke(1.dp, NeonBlue.copy(alpha = 0.7f))
            ) {
                Icon(
                    imageVector = Icons.Filled.Refresh,
                    contentDescription = "Rescan",
                    tint = NeonBlue,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Rescan", color = TextPrimary)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            leadingIcon = {
                Icon(Icons.Filled.Search, contentDescription = null, tint = NeonBlue)
            },
            placeholder = {
                Text("Search installed games...", color = TextSecondary)
            },
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = CardSlate,
                unfocusedContainerColor = CardSlate,
                focusedBorderColor = ElectricCyan,
                unfocusedBorderColor = BorderGlow,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            )
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(GameCategory.entries) { category ->
                val active = category == selectedCategory
                FilterChip(
                    selected = active,
                    onClick = { selectedCategory = category },
                    label = { Text(category.label) },
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = CardSlate,
                        labelColor = TextSecondary,
                        selectedContainerColor = NeonBlue.copy(alpha = 0.25f),
                        selectedLabelColor = TextPrimary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (filteredGames.isEmpty()) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = CardSlate,
                border = BorderStroke(1.dp, BorderGlow)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "No matching games found",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Try clearing your search filter, switching categories, or enabling heuristic game detection in Settings.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 114.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(filteredGames, key = { it.packageName }) { game ->
                    GamePosterCard(
                        game = game,
                        onClick = { onLaunchGame(game) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
fun AvatarCustomizationScreen(
    prefs: LauncherPrefs,
    onBack: () -> Unit,
    onProfileNameChange: (String) -> Unit,
    onSelectPreset: (String) -> Unit,
    onPickGalleryImage: () -> Unit,
    onCompleteSetup: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = TextPrimary
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    Text(
                        text = "Avatar & Profile Setup",
                        style = MaterialTheme.typography.headlineMedium,
                        color = TextPrimary
                    )
                    Text(
                        text = "Pick any built-in avatar or upload from your gallery",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }

            UserAvatarBadge(prefs = prefs, size = 54.dp)
        }

        OutlinedTextField(
            value = prefs.profileName,
            onValueChange = onProfileNameChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = { Text("Console Player Tag", color = TextSecondary) },
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = CardSlate,
                unfocusedContainerColor = CardSlate,
                focusedBorderColor = ElectricCyan,
                unfocusedBorderColor = BorderGlow,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            )
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = onPickGalleryImage,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = NeonBlue.copy(alpha = 0.25f),
                    contentColor = TextPrimary
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.PhotoLibrary,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Upload from Gallery")
            }

            Button(
                onClick = onCompleteSetup,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CyberPurple,
                    contentColor = TextPrimary
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Save Avatar")
            }
        }

        Text(
            text = "Built-in Gaming, Anime, Futuristic & Abstract Avatars",
            style = MaterialTheme.typography.titleMedium,
            color = TextPrimary
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 136.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(PresetAvatars.items, key = { it.id }) { preset ->
                val isSelected = prefs.customAvatarPath == null && prefs.avatarPresetId == preset.id
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onSelectPreset(preset.id) },
                    shape = RoundedCornerShape(16.dp),
                    color = CardSlate,
                    border = BorderStroke(
                        width = if (isSelected) 2.dp else 1.dp,
                        color = if (isSelected) ElectricCyan else BorderGlow.copy(alpha = 0.65f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(
                                        listOf(Color(preset.primaryHex), Color(preset.secondaryHex))
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = preset.glyph, fontSize = 24.sp, color = TextPrimary)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = preset.name,
                            style = MaterialTheme.typography.labelLarge,
                            color = TextPrimary
                        )
                        Text(
                            text = preset.styleTag,
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricCyan
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CompanionHubScreen(
    title: String,
    subtitle: String,
    isInstalled: Boolean,
    primaryActionLabel: String,
    secondaryActionLabel: String? = null,
    honestNote: String,
    onBack: () -> Unit,
    onPrimaryAction: () -> Unit,
    onSecondaryAction: (() -> Unit)? = null,
    isTerminalHub: Boolean = false,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = TextPrimary
                )
            }
            Spacer(modifier = Modifier.width(6.dp))
            Column {
                Text(title, style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = CardSlate,
            border = BorderStroke(1.dp, BorderGlow)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (isTerminalHub) Icons.Filled.Terminal else Icons.Rounded.ShoppingBag,
                        contentDescription = null,
                        tint = if (isTerminalHub) ElectricCyan else CyberPurple,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = if (isInstalled) "Installed on Device" else "Not Detected Yet",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isInstalled) ElectricCyan else TextSecondary
                    )
                }

                Text(
                    text = honestNote,
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextSecondary
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onPrimaryAction,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NeonBlue.copy(alpha = 0.3f))
                    ) {
                        Text(primaryActionLabel, color = TextPrimary)
                    }
                    if (secondaryActionLabel != null && onSecondaryAction != null) {
                        OutlinedButton(
                            onClick = onSecondaryAction,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.7f))
                        ) {
                            Text(secondaryActionLabel, color = TextPrimary)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ConsoleSettingsScreen(
    prefs: LauncherPrefs,
    onBack: () -> Unit,
    onUpdatePrefs: (LauncherPrefs) -> Unit,
    onOpenAvatarSetup: () -> Unit,
    onSwitchToPhone: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = TextPrimary
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Console Settings",
                    style = MaterialTheme.typography.headlineMedium,
                    color = TextPrimary
                )
            }
        }

        item {
            SettingsCard(title = "Avatar & Profile") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        UserAvatarBadge(prefs = prefs, size = 46.dp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(prefs.profileName, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                            Text(
                                text = if (prefs.customAvatarPath != null) "Custom Gallery Avatar" else "Preset Avatar: ${prefs.avatarPresetId}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }
                    Button(
                        onClick = onOpenAvatarSetup,
                        colors = ButtonDefaults.buttonColors(containerColor = CyberPurple)
                    ) {
                        Text("Customize", color = TextPrimary)
                    }
                }
            }
        }

        item {
            SettingsCard(title = "Wallpaper & Theme Accent") {
                Text("Wallpaper Backdrop", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("neon_grid" to "Neon Grid", "deep_nebula" to "Deep Nebula").forEach { (key, label) ->
                        FilterChip(
                            selected = prefs.wallpaperStyle == key,
                            onClick = { onUpdatePrefs(prefs.copy(wallpaperStyle = key)) },
                            label = { Text(label) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text("Accent Glow", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(
                        "neon_blue" to "Neon Blue",
                        "electric_cyan" to "Electric Cyan",
                        "cyber_purple" to "Cyber Purple"
                    ).forEach { (key, label) ->
                        FilterChip(
                            selected = prefs.accentTheme == key,
                            onClick = { onUpdatePrefs(prefs.copy(accentTheme = key)) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        }

        item {
            SettingsCard(title = "Game Library & Launcher Preferences") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Heuristic Game Detection",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "Include known game titles even when a publisher omits CATEGORY_GAME.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                    Switch(
                        checked = prefs.includeHeuristicGames,
                        onCheckedChange = { checked ->
                            onUpdatePrefs(prefs.copy(includeHeuristicGames = checked))
                        },
                        colors = SwitchDefaults.colors(checkedTrackColor = NeonBlue)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = onSwitchToPhone,
                    border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.75f))
                ) {
                    Icon(Icons.Filled.Smartphone, contentDescription = null, tint = ElectricCyan)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Switch to Android Home Launcher", color = TextPrimary)
                }
            }
        }

        item {
            SettingsCard(title = "Console Information") {
                Text("Launcher: EliOS GL (com.elormes.eliosgl) v1.0.0", color = TextPrimary, style = MaterialTheme.typography.bodyLarge)
                Text(
                    "Runs as a standard Android launcher activity without root, system partition changes, or hidden game sandboxing.",
                    color = TextSecondary,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
private fun SettingsCard(
    title: String,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = CardSlate,
        border = BorderStroke(1.dp, BorderGlow.copy(alpha = 0.7f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = ElectricCyan
            )
            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
fun ConsoleBackdrop(
    wallpaperStyle: String,
    modifier: Modifier = Modifier
) {
    val brush = if (wallpaperStyle == "deep_nebula") {
        Brush.radialGradient(
            colors = listOf(
                Color(0xFF1E1342),
                Color(0xFF0C162E),
                VoidNavy
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFF071124),
                VoidNavy,
                Color(0xFF140D29)
            )
        )
    }
    Box(modifier = modifier.background(brush))
}
