# Justfile for Condition Framework
# Standalone Framework (SF-03)
# ⚠️ ZERO HYTALE IMPORTS ALLOWED - This is a platform-agnostic library

# Default recipe
default: build

# ============================================================
# BUILD COMMANDS
# ============================================================

# Build the project
build:
    @echo "🔨 Building Condition Framework..."
    mvn package -DskipTests
    @echo "✅ Build complete"

# Clean build artifacts
clean:
    @echo "🧹 Cleaning..."
    mvn clean

# Full rebuild
rebuild: clean build

# ============================================================
# TEST COMMANDS
# ============================================================

# Run all tests
test:
    @echo "🧪 Running tests..."
    mvn test

# Run tests with coverage
test-coverage:
    @echo "🧪 Running tests with coverage..."
    mvn test jacoco:report
    @echo "📊 Report: target/site/jacoco/index.html"

# Run specific test class
test-class class:
    @echo "🧪 Running test class: {{class}}..."
    mvn test -Dtest={{class}}

# ============================================================
# INSTALL
# ============================================================

# Install to local Maven repository
install:
    @echo "📦 Installing to local Maven repo..."
    mvn install -DskipTests
    @echo "✅ Installed"

# Install with tests
install-with-tests:
    @echo "📦 Installing with tests..."
    mvn install
    @echo "✅ Installed"

# ============================================================
# QUALITY
# ============================================================

# Run checkstyle
checkstyle:
    @echo "🔍 Running checkstyle..."
    mvn checkstyle:check

# Verify no Hytale imports
check-imports:
    @echo "🔍 Checking for Hytale imports..."
    @! grep -r "import com.hypixel.hytale" src/ || (echo "⛔ HYTALE IMPORTS FOUND!" && exit 1)
    @echo "✅ No Hytale imports found"

# ============================================================
# DOCS
# ============================================================

# Generate JavaDoc
javadoc:
    @echo "📚 Generating JavaDoc..."
    mvn javadoc:javadoc
    @echo "📚 Documentation: target/site/apidocs/index.html"
