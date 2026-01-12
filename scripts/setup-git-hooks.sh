#!/bin/bash

# Setup Git Hooks Script
# This script sets up pre-commit hooks for code quality checks

echo "Setting up Git hooks..."

# Create hooks directory if it doesn't exist
mkdir -p .git/hooks

# Create pre-commit hook
cat > .git/hooks/pre-commit << 'EOF'
#!/bin/bash

echo "Running pre-commit checks..."

# Run ktlint check
echo "Running ktlint..."
./gradlew ktlintCheck --daemon

if [ $? -ne 0 ]; then
    echo "❌ ktlint check failed. Running ktlintFormat to fix..."
    ./gradlew ktlintFormat --daemon
    echo "✅ Code formatted. Please review changes and commit again."
    exit 1
fi

# Run detekt
echo "Running detekt..."
./gradlew detekt --daemon

if [ $? -ne 0 ]; then
    echo "❌ detekt check failed. Please fix the issues and commit again."
    echo "Check the report at: build/reports/detekt/detekt.html"
    exit 1
fi

echo "✅ All pre-commit checks passed!"
exit 0
EOF

# Make the pre-commit hook executable
chmod +x .git/hooks/pre-commit

echo "✅ Git hooks installed successfully!"
echo ""
echo "The following hooks have been set up:"
echo "  - pre-commit: Runs ktlint and detekt before each commit"
echo ""
echo "To skip hooks (not recommended), use: git commit --no-verify"

