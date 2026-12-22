#!/usr/bin/env bash
# Compiles and tests every project. Each folder under projects/ is independent
# (default package), so each one is compiled and tested on its own.
#
# Usage: ./run-tests.sh [project ...]     e.g. ./run-tests.sh task-list concurrency/golf-club
# JUnit is downloaded once to .lib/. Set JUNIT_JAR to use another copy.
set -euo pipefail
cd "$(dirname "$0")"

JUNIT_VERSION=1.10.1
if [ -z "${JUNIT_JAR:-}" ]; then
    JUNIT_JAR=".lib/junit-platform-console-standalone-$JUNIT_VERSION.jar"
    if [ ! -f "$JUNIT_JAR" ]; then
        mkdir -p .lib
        curl -fsSL --retry 5 --retry-delay 10 --retry-all-errors -o "$JUNIT_JAR.part" "https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/$JUNIT_VERSION/junit-platform-console-standalone-$JUNIT_VERSION.jar"
        mv "$JUNIT_JAR.part" "$JUNIT_JAR"
    fi
fi

if [ $# -eq 0 ]; then
    set -- $(find projects -name '*.java' -not -path '*/test/*' -exec dirname {} \; | sort -u | sed 's|^projects/||')
fi

failed=()
for project in "$@"; do
    echo "== $project"
    out="build/$project"
    rm -rf "$out"
    mkdir -p "$out"
    if ! javac -encoding UTF-8 -cp "$JUNIT_JAR" -d "$out" $(find "projects/$project" -name '*.java'); then
        failed+=("$project (compilation)")
    elif ! java -cp "$JUNIT_JAR:$out" org.junit.platform.console.ConsoleLauncher execute \
            --scan-classpath "$out" --fail-if-no-tests --disable-banner --details=summary; then
        failed+=("$project (tests)")
    fi
done

if [ ${#failed[@]} -gt 0 ]; then
    printf 'FAILED: %s\n' "${failed[@]}"
    exit 1
fi
echo "All projects compile and pass their tests."
