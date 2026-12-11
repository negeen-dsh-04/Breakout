@echo off
setlocal
pushd "%~dp0" || (pause & exit /b 1)
set "JAVA=java.exe"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "JAVA=%JAVA_HOME%\bin\java.exe"
"%JAVA%" -jar "%CD%\Breakout.jar"
if errorlevel 1 (
  echo.
  echo Could not run Breakout. Install Java 17 or newer and check JAVA_HOME or PATH.
  echo Keep Breakout.jar next to Run.bat. See Guide-FA.html for help.
  pause
  popd
  exit /b 1
)
popd
