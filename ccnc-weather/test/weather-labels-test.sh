#!/bin/bash
# Off-car test for weather labels. No Android SDK or live weather feed needed.
set -euo pipefail
cd "$(dirname "$0")/.."
T=$(mktemp -d); trap 'rm -rf "$T"' EXIT
COMMON=../ccnc-common/java/dev/ccnc/common
javac -source 8 -target 8 -Xlint:-options -encoding UTF-8 -d "$T" \
    "$COMMON/Lang.java" "$COMMON/WeatherLabels.java" test/WeatherLabelsTest.java
java -cp "$T" dev.ccnc.common.WeatherLabelsTest
