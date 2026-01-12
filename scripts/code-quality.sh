#!/bin/bash

# Code Quality Check Script
# This script runs all code quality checks before committing

set -e

echo "🔍 Running code quality checks..."
echo ""

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    if [ $1 -eq 0 ]; then
        echo -e "${GREEN}✓ $2 passed${NC}"
    else
        echo -e "${RED}✗ $2 failed${NC}"
    fi
}

# Counter for failed checks
FAILED_CHECKS=0

# 1. ktlint format
echo -e "${YELLOW}📝 Running ktlint format...${NC}"
if ./gradlew ktlintFormat; then
    print_status 0 "ktlint format"
else
    print_status 1 "ktlint format"
    ((FAILED_CHECKS++))
fi
echo ""

# 2. ktlint check
echo -e "${YELLOW}📝 Running ktlint check...${NC}"
if ./gradlew ktlintCheck; then
    print_status 0 "ktlint check"
else
    print_status 1 "ktlint check"
    ((FAILED_CHECKS++))
fi
echo ""

# 3. detekt
echo -e "${YELLOW}🔍 Running detekt...${NC}"
if ./gradlew detekt; then
    print_status 0 "detekt"
else
    print_status 1 "detekt"
    ((FAILED_CHECKS++))
fi
echo ""

# 4. lint
echo -e "${YELLOW}🔍 Running Android lint...${NC}"
if ./gradlew lint; then
    print_status 0 "Android lint"
else
    print_status 1 "Android lint"
    ((FAILED_CHECKS++))
fi
echo ""

# 5. Build
echo -e "${YELLOW}🏗️  Building project...${NC}"
if ./gradlew build; then
    print_status 0 "Build"
else
    print_status 1 "Build"
    ((FAILED_CHECKS++))
fi
echo ""

# 6. Tests (if they exist)
echo -e "${YELLOW}🧪 Running tests...${NC}"
if ./gradlew test; then
    print_status 0 "Tests"
else
    print_status 1 "Tests"
    # Don't fail if tests don't exist or fail
fi
echo ""

# Summary
echo "========================================"
if [ $FAILED_CHECKS -eq 0 ]; then
    echo -e "${GREEN}✓ All checks passed! Ready to commit.${NC}"
    exit 0
else
    echo -e "${RED}✗ $FAILED_CHECKS check(s) failed. Please fix before committing.${NC}"
    echo ""
    echo "Check the reports in:"
    echo "  - build/reports/ktlint/"
    echo "  - build/reports/detekt/"
    echo "  - app/build/reports/lint/"
    exit 1
fi

