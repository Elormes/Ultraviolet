# EliOS GL

**EliOS GL** (`com.elormes.eliosgl`) is a gaming console launcher for Android built with **Kotlin** and **Jetpack Compose**, designed with a dark navy/black console aesthetic, neon blue/cyan/purple accents, and responsive layouts tailored for screens such as the **OUKITEL C53**.

## Features Included
- **Console Home Screen:** EliOS GL controller emblem & branding, customizable user avatar badge, anime-inspired hero banner with a **Get Started** action, live **System Info** card (available storage, RAM usage, and performance status), **My Games** horizontal card row with **See All**, and **Quick Launch** tiles (**Game Library**, **TapTap**, **Termux**, **Settings**, and **Switch to Phone**).
- **Avatar Customization:** Built-in gaming, anime-inspired, futuristic, and abstract presets plus gallery image import (`GetContent` / `PickVisualMedia`) persisted across restarts.
- **Game Library:** Automatic installed game detection via `PackageManager` (`QUERY_ALL_PACKAGES` + game category / heuristics) separate from general phone apps, with instant search and category filtering.
- **TapTap & Termux Integration:** Direct launch support for **TapTap** (`com.taptap` / `com.taptap.global`) and **Termux** (`com.termux`), plus an optional **TapTap Game Discovery** view (opens TapTap if installed or lets you launch/open TapTap discovery links in-app/browser without faking isolated sandboxed game containers).
- **Switch to Phone:** Opens the Android home launcher chooser / returns cleanly to the stock Android launcher without modifying system partitions or disabling system apps.
- **Settings & Persistent Preferences:** Avatar picker/gallery upload, wallpaper style presets, neon accent theme mode, game library scan preferences, console info, and launcher behavior persisted via `SharedPreferences` / internal storage.

## Building in AICrea
1. Commit/push changes are on the repository default branch.
2. Open **Versions** in **AICrea** to start a Gradle APK build.
