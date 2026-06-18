#!/bin/sh
# ----------------------------------------------------------------------------
# Apache Maven Wrapper startup script
# Generated for this project
# ----------------------------------------------------------------------------

# Resolve links - $0 may be a link
PRG="$0"
while [ -h "$PRG" ]; do
  ls=`ls -ld "$PRG"`
  link=`expr "$ls" : '.*-> \(.*\)$'`
  if expr "x$link" : 'x/' > /dev/null; then
    PRG="$link"
  else
    PRG=`dirname "$PRG"`"$link"
  fi
done

BASE_DIR=`dirname "$PRG"`

# shellcheck disable=SC2006
APP_HOME=`cd "$BASE_DIR" && pwd`

WRAPPER_JAR="$APP_HOME/.mvn/wrapper/maven-wrapper.jar"
WRAPPER_PROPERTIES="$APP_HOME/.mvn/wrapper/maven-wrapper.properties"

if [ ! -r "$WRAPPER_JAR" ]; then
  echo "Missing Maven wrapper jar: $WRAPPER_JAR" 1>&2
  exit 1
fi

JAVA_EXE="java"

exec "$JAVA_EXE" \
  -jar "$WRAPPER_JAR" \
  -Dmaven.multiModuleProjectDirectory="$APP_HOME" \
  $@ \
  -f "$APP_HOME/pom.xml"

