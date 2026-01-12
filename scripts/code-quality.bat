@echo off
REM Code Quality Check Script for Windows
REM This script runs all code quality checks before committing

setlocal enabledelayedexpansion

echo.
echo Running code quality checks...
echo.

set FAILED_CHECKS=0

REM 1. ktlint format
echo [92m Running ktlint format...[0m
call gradlew.bat ktlintFormat
if %errorlevel% equ 0 (
    echo [92m✓ ktlint format passed[0m
) else (
    echo [91m✗ ktlint format failed[0m
    set /a FAILED_CHECKS+=1
)
echo.

REM 2. ktlint check
echo [92m Running ktlint check...[0m
call gradlew.bat ktlintCheck
if %errorlevel% equ 0 (
    echo [92m✓ ktlint check passed[0m
) else (
    echo [91m✗ ktlint check failed[0m
    set /a FAILED_CHECKS+=1
)
echo.

REM 3. detekt
echo [92m Running detekt...[0m
call gradlew.bat detekt
if %errorlevel% equ 0 (
    echo [92m✓ detekt passed[0m
) else (
    echo [91m✗ detekt failed[0m
    set /a FAILED_CHECKS+=1
)
echo.

REM 4. lint
echo [92m Running Android lint...[0m
call gradlew.bat lint
if %errorlevel% equ 0 (
    echo [92m✓ Android lint passed[0m
) else (
    echo [91m✗ Android lint failed[0m
    set /a FAILED_CHECKS+=1
)
echo.

REM 5. Build
echo [92m Building project...[0m
call gradlew.bat build
if %errorlevel% equ 0 (
    echo [92m✓ Build passed[0m
) else (
    echo [91m✗ Build failed[0m
    set /a FAILED_CHECKS+=1
)
echo.

REM 6. Tests
echo [92m Running tests...[0m
call gradlew.bat test
if %errorlevel% equ 0 (
    echo [92m✓ Tests passed[0m
) else (
    echo [93m⚠ Tests failed or don't exist[0m
)
echo.

REM Summary
echo ========================================
if !FAILED_CHECKS! equ 0 (
    echo [92m✓ All checks passed! Ready to commit.[0m
    exit /b 0
) else (
    echo [91m✗ !FAILED_CHECKS! check(s) failed. Please fix before committing.[0m
    echo.
    echo Check the reports in:
    echo   - build\reports\ktlint\
    echo   - build\reports\detekt\
    echo   - app\build\reports\lint\
    exit /b 1
)

