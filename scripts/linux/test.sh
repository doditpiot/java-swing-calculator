#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
cd "$ROOT_DIR"

./scripts/linux/build.sh
mkdir -p build/test-classes
javac -encoding UTF-8 -cp build/classes -d build/test-classes src/test/java/com/hamaili/calculator/*.java
java -cp build/classes:build/test-classes com.hamaili.calculator.CalculatorEngineSmokeTest
