#!/bin/bash
set -euo pipefail
cd "$(dirname "$0")/.."
out=$(mktemp -d)
trap 'rm -rf -- "$out"' EXIT
javac -encoding UTF-8 -d "$out" src/main/java/dev/ccnc/navi/{Hangul,SearchQuery}.java test/SearchQueryTest.java
java -cp "$out" dev.ccnc.navi.SearchQueryTest
