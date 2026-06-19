#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
cd "$ROOT_DIR"

mkdir -p build/classes
javac -encoding UTF-8 -d build/classes src/main/java/com/hamaili/calculator/*.java

echo "Build finished: build/classes"
