#!/usr/bin/env sh
##############################################################################
# Maven Wrapper
set -e
PRG="$0"
while [ -h "$PRG" ] ; do
  ls=$(ls -ld "$PRG")
  link=$(expr "$ls" : '.*-> \(.*\)$')
  if expr "$link" : '/.*' > /dev/null; then
    PRG="$link"
  else
    PRG=$(dirname "$PRG")/"$link"
  fi
done
SCRIPT_DIR=$(cd "$(dirname "$PRG")" && pwd)
MVNW_DIR="$SCRIPT_DIR/.mvn/wrapper"
if [ -n "$JAVA_HOME" ]; then
  JAVA_CMD="$JAVA_HOME/bin/java"
else
  JAVA_CMD=java
fi
exec "$JAVA_CMD" -Dmaven.multiModuleProjectDirectory="$SCRIPT_DIR" -cp "$MVNW_DIR/maven-wrapper.jar" org.apache.maven.wrapper.MavenWrapperMain "$@"
