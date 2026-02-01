@echo off
set "JAVA_HOME=C:\Program Files\Java\jdk-14.0.1"
if not exist "%JAVA_HOME%\bin\java.exe" (
    echo JAVA_HOME not found at %JAVA_HOME%
    echo Trying short path...
    set "JAVA_HOME=C:\Progra~1\Java\jdk-14.0.1"
)

if not exist "%JAVA_HOME%\bin\java.exe" (
    echo JAVA_HOME still not found!
    exit /b 1
)

echo Using JAVA_HOME: %JAVA_HOME%
call gradlew.bat :TMessagesProj:assembleAfatDebug --stacktrace --no-configuration-cache > build_log.txt 2>&1
type build_log.txt
