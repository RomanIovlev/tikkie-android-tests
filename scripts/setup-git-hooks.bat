@echo off
REM Setup Git Hooks Script for Windows
REM This script sets up pre-commit hooks for code quality checks

echo Setting up Git hooks...
echo.

REM Create hooks directory if it doesn't exist
if not exist ".git\hooks" mkdir ".git\hooks"

REM Create pre-commit hook
(
echo #!/bin/bash
echo.
echo echo "Running pre-commit checks..."
echo.
echo # Run ktlint check
echo echo "Running ktlint..."
echo ./gradlew ktlintCheck --daemon
echo.
echo if [ $? -ne 0 ]; then
echo     echo "❌ ktlint check failed. Running ktlintFormat to fix..."
echo     ./gradlew ktlintFormat --daemon
echo     echo "✅ Code formatted. Please review changes and commit again."
echo     exit 1
echo fi
echo.
echo # Run detekt
echo echo "Running detekt..."
echo ./gradlew detekt --daemon
echo.
echo if [ $? -ne 0 ]; then
echo     echo "❌ detekt check failed. Please fix the issues and commit again."
echo     echo "Check the report at: build/reports/detekt/detekt.html"
echo     exit 1
echo fi
echo.
echo echo "✅ All pre-commit checks passed!"
echo exit 0
) > .git\hooks\pre-commit

echo Git hooks installed successfully!
echo.
echo The following hooks have been set up:
echo   - pre-commit: Runs ktlint and detekt before each commit
echo.
echo To skip hooks (not recommended^), use: git commit --no-verify
echo.
pause

