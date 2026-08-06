@echo off
setlocal
set MVNW_DIR=%~dp0\.mvn\wrapper
if defined JAVA_HOME (
  "%JAVA_HOME%\bin\java" -Dmaven.multiModuleProjectDirectory="%~dp0" -cp "%MVNW_DIR%\maven-wrapper.jar" org.apache.maven.wrapper.MavenWrapperMain %*
) else (
  java -Dmaven.multiModuleProjectDirectory="%~dp0" -cp "%MVNW_DIR%\maven-wrapper.jar" org.apache.maven.wrapper.MavenWrapperMain %*
)
