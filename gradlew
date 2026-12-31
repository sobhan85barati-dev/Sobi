#!/bin/sh
# Uses the wrapper jar if present, otherwise an installed Gradle (8.9).
DIR=$(cd "$(dirname "$0")" && pwd)
JAR="$DIR/gradle/wrapper/gradle-wrapper.jar"
if [ -f "$JAR" ]; then
  exec java -classpath "$JAR" org.gradle.wrapper.GradleWrapperMain "$@"
fi
if command -v gradle >/dev/null 2>&1; then
  exec gradle -p "$DIR" "$@"
fi
echo "Install Gradle 8.9 and run: gradle wrapper --gradle-version 8.9" >&2
exit 1
