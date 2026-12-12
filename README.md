# Personal Assistant

Kotlin/Jetpack Compose Android chat app with local conversation storage and
on-device GGUF inference through the llama.cpp Android binding.

## Local model

The APK does not contain model weights. On the phone, download a compatible
Qwen instruct GGUF separately, then use **Load GGUF** in the app to copy it to
private app storage. For an 8 GB device, start with Q4_K_M quantization and a
4,096-token context. The app keeps the latest conversation turns as context
after a model reload.

Model formats and architectures supported by llama.cpp can change. If the
selected GGUF architecture is unsupported, the app reports the load error;
use a Qwen GGUF supported by the pinned llama.cpp revision.

## Build

The `Android debug build` GitHub Actions workflow installs the Android SDK,
NDK, and CMake on the runner, builds an arm64 debug APK, and uploads it as the
`personal-assistant-debug-apk` artifact. The llama.cpp dependency is a pinned
Git submodule, so clone with submodules enabled.

The build requires Android API 36, NDK 29.0.13113456, and CMake 3.31.6. Local
inference currently targets arm64 Android devices with API 33 or newer.

The workflow currently publishes a debug APK. Install it for testing only:
GitHub-hosted debug signing keys are not stable across runs, so later APKs
cannot update an earlier install while preserving its app data. A protected,
stable signing key must be configured before distributing update APKs.
