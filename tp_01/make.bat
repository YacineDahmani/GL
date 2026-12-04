@echo off
setlocal enabledelayedexpansion

set "SRC_DIR=code"
set "DIST_DIR=dist"
set "MAIN_CLASS=TestParallelepipede"

if not "%~1"=="" (
    set "MAIN_CLASS=%~1"
)

if not exist "%SRC_DIR%" mkdir "%SRC_DIR%"
if not exist "%DIST_DIR%" mkdir "%DIST_DIR%"

dir /b "%SRC_DIR%\*.java" >nul 2>&1
if errorlevel 1 (
    echo  No Java source files found in "%SRC_DIR%".
    exit /b 1
)

set "SOURCES_LIST=%TEMP%\sources_%RANDOM%.txt"
type nul > "%SOURCES_LIST%"
for /r "%SRC_DIR%" %%F in (*.java) do (
    set "SOURCE_FILE=%%F"
    set "SOURCE_FILE=!SOURCE_FILE:\=/!"
    echo "!SOURCE_FILE!" >> "%SOURCES_LIST%"
)

echo  Compiling Java sources from %SRC_DIR% into %DIST_DIR%...
javac -d "%DIST_DIR%" @"%SOURCES_LIST%"
set "BUILD_STATUS=%ERRORLEVEL%"

if exist "%SOURCES_LIST%" del "%SOURCES_LIST%"

if not "%BUILD_STATUS%"=="0" (
    echo  Compilation failed.
    exit /b %BUILD_STATUS%
)
echo  Compilation successful.

if exist "%DIST_DIR%\%MAIN_CLASS%.class" (
    echo  Executing %MAIN_CLASS%...
    echo --------------------------------------------------
    java -cp "%DIST_DIR%" "%MAIN_CLASS%"
    echo --------------------------------------------------
) else (
    echo  Main class "%MAIN_CLASS%" not found in %DIST_DIR%.
    echo Usage: make.bat MainClassName
)

endlocal
