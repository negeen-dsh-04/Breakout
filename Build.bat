@echo off
setlocal
pushd "%~dp0" || (pause & exit /b 1)
set "JAVAC=javac.exe"
set "JAR=jar.exe"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" (
  set "JAVAC=%JAVA_HOME%\bin\javac.exe"
  set "JAR=%JAVA_HOME%\bin\jar.exe"
)
set "WORK=%TEMP%\Breakout-build-%RANDOM%-%RANDOM%"
if exist "%WORK%" goto fail
mkdir "%WORK%\classes" || goto fail
"%JAVAC%" --release 17 -encoding UTF-8 -sourcepath src -d "%WORK%\classes" src\breakout\Main.java || goto cleanupfail
"%JAR%" --create --file "%WORK%\Breakout.jar" --main-class breakout.Main -C "%WORK%\classes" . || goto cleanupfail
copy /y "%WORK%\Breakout.jar" Breakout.jar >nul || goto cleanupfail
rmdir /s /q "%WORK%"
echo Build complete. Double-click Run.bat to play.
pause
popd
exit /b 0
:cleanupfail
rmdir /s /q "%WORK%"
:fail
echo Build failed. Install JDK 17 or newer and check JAVA_HOME or PATH.
pause
popd
exit /b 1
