#!/usr/bin/env bash
set -euo pipefail

source_file="third_party/llama.cpp/examples/llama.android/lib/src/main/cpp/ai_chat.cpp"
expected='constexpr int   DEFAULT_CONTEXT_SIZE    = 8192;'
patched='constexpr int   DEFAULT_CONTEXT_SIZE    = 4096;'

if grep -Fq "$patched" "$source_file"; then
    exit 0
fi

grep -Fq "$expected" "$source_file"
git apply --check --directory=third_party/llama.cpp patches/llama-context-size.patch
git apply --directory=third_party/llama.cpp patches/llama-context-size.patch
