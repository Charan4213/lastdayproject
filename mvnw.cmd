@ECHO OFF
SETLOCAL

set BASEDIR=%~dp0

if "%MAVEN_PROJECTBASEDIR%"=="" set MAVEN_PROJECTBASEDIR=%BASEDIR%

set WRAPPER_JAR=%BASEDIR%\.mvn\wrapper\maven-wrapper.jar
set WRAPPER_PROPERTIES=%BASEDIR%\.mvn\wrapper\maven-wrapper.properties

if not exist "%WRAPPER_JAR%" (
  echo Missing Maven wrapper jar: %WRAPPER_JAR%
  exit /b 1
)

set JAVA_EXE=java

%JAVA_EXE% -jar "%WRAPPER_JAR%" -Dmaven.multiModuleProjectDirectory="%MAVEN_PROJECTBASEDIR%" %* -f "%BASEDIR%pom.xml"
ENDLOCAL

