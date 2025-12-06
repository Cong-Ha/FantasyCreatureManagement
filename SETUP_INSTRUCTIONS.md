# Setup Instructions

## Fantasy Creature Management System - Setup Guide

---

## Prerequisites

Before running this project, ensure you have the following installed:

1. **Java Development Kit (JDK) 11 or higher**
   - Download from: https://adoptium.net/ or https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **Apache Maven 3.6 or higher**
   - Download from: https://maven.apache.org/download.cgi
   - Installation guide: https://maven.apache.org/install.html
   - Verify installation: `mvn -version`

3. **IDE (Optional but Recommended)**
   - IntelliJ IDEA Community Edition (Recommended): https://www.jetbrains.com/idea/download/
   - Eclipse: https://www.eclipse.org/downloads/
   - VS Code with Java Extension Pack: https://code.visualstudio.com/

---

## Installation Steps

### Step 1: Install Java (if not installed)

**On macOS:**
```bash
# Using Homebrew
brew install openjdk@11

# Or download from Adoptium
open https://adoptium.net/
```

**On Windows:**
1. Download JDK installer from https://adoptium.net/
2. Run the installer
3. Add Java to PATH:
   - Right-click "This PC" → Properties → Advanced System Settings
   - Environment Variables → Add to PATH: `C:\Program Files\Eclipse Adoptium\jdk-11.0.x-hotspot\bin`

**On Linux:**
```bash
sudo apt update
sudo apt install openjdk-11-jdk
```

### Step 2: Install Maven

**On macOS:**
```bash
# Using Homebrew
brew install maven
```

**On Windows:**
1. Download Maven from https://maven.apache.org/download.cgi
2. Extract to `C:\Program Files\Apache\maven`
3. Add to PATH: `C:\Program Files\Apache\maven\bin`

**On Linux:**
```bash
sudo apt update
sudo apt install maven
```

### Step 3: Verify Installation

```bash
java -version    # Should show Java 11 or higher
mvn -version     # Should show Maven 3.6 or higher
```

---

## Building the Project

### Option 1: Using Maven (Recommended)

```bash
# Navigate to project directory
cd /path/to/FinalProject

# Clean and compile
mvn clean compile

# Run tests
mvn test

# Package as JAR (optional)
mvn package
```

### Option 2: Using IDE

#### IntelliJ IDEA:
1. Open IntelliJ IDEA
2. File → Open → Select the FinalProject folder
3. Wait for Maven to import dependencies automatically
4. Right-click on `MainApplication.java` → Run

#### Eclipse:
1. File → Import → Maven → Existing Maven Projects
2. Select the FinalProject folder
3. Right-click on project → Maven → Update Project
4. Right-click on `MainApplication.java` → Run As → Java Application

#### VS Code:
1. Open the FinalProject folder in VS Code
2. Install "Extension Pack for Java" if not installed
3. VS Code will automatically detect Maven project
4. Press F5 or click Run to start

---

## Running the Application

### Method 1: Using Maven

```bash
mvn exec:java
```

### Method 2: Running Compiled Classes

```bash
# After running mvn compile
java -cp target/classes com.fantasy.creatures.ui.MainApplication
```

### Method 3: Running JAR File (after mvn package)

```bash
java -jar target/fantasy-creature-management-1.0.0.jar
```

### Method 4: Generate Sample Data First

```bash
# Generate sample creatures
mvn exec:java -Dexec.mainClass="com.fantasy.creatures.util.SampleDataGenerator"

# Then run main application
mvn exec:java
```

---

## Running Unit Tests

### Run All Tests:
```bash
mvn test
```

### Run Specific Test Class:
```bash
mvn test -Dtest=DragonTest
mvn test -Dtest=UnicornTest
mvn test -Dtest=PhoenixTest
mvn test -Dtest=CreatureManagerTest
mvn test -Dtest=FileHandlerTest
```

### Run with Detailed Output:
```bash
mvn test -X
```

### Generate Test Coverage Report (requires jacoco plugin):
```bash
mvn test jacoco:report
# Report will be in: target/site/jacoco/index.html
```

---

## Troubleshooting

### Issue: "mvn: command not found"

**Solution:** Maven is not installed or not in PATH
- Verify installation: Follow Step 2 above
- Check PATH: `echo $PATH` (Mac/Linux) or `echo %PATH%` (Windows)
- Restart terminal after installation

### Issue: "JAVA_HOME not set"

**Solution:** Set JAVA_HOME environment variable

**Mac/Linux:**
```bash
export JAVA_HOME=$(/usr/libexec/java_home)
# Add to ~/.bash_profile or ~/.zshrc to make permanent
```

**Windows:**
1. System Properties → Environment Variables
2. New System Variable:
   - Name: `JAVA_HOME`
   - Value: `C:\Program Files\Eclipse Adoptium\jdk-11.0.x-hotspot`

### Issue: "Cannot find Gson classes"

**Solution:** Maven dependencies not downloaded
```bash
mvn clean install -U
```

### Issue: "Tests failing"

**Solution:** Check test output for specific failures
```bash
mvn test -X  # Detailed output
```

Common causes:
- File permissions for test files
- Existing test files not cleaned up
- Run: `mvn clean test`

### Issue: "Port already in use" or similar

**Solution:** This is a console application with no server, shouldn't happen
- If it does, check for other Java processes: `jps` command
- Kill if necessary: `kill <process-id>`

---

## Project Structure Verification

After setup, verify these files exist:

```
FinalProject/
├── src/main/java/com/fantasy/creatures/
│   ├── ability/Ability.java
│   ├── model/CreatureObjective.java
│   ├── model/Dragon.java
│   ├── model/Unicorn.java
│   ├── model/Phoenix.java
│   ├── manager/CreatureManager.java
│   ├── util/FileHandler.java
│   ├── util/SampleDataGenerator.java
│   └── ui/MainApplication.java
├── src/test/java/com/fantasy/creatures/
│   ├── model/DragonTest.java
│   ├── model/UnicornTest.java
│   ├── model/PhoenixTest.java
│   ├── manager/CreatureManagerTest.java
│   └── util/FileHandlerTest.java
├── pom.xml
└── README.md
```

Run this command to verify:
```bash
find src -name "*.java" | wc -l
# Should output: 14 (9 main + 5 test)
```

---

## Quick Start Guide

For first-time users:

1. **Install Java and Maven** (see steps above)

2. **Clone/Extract Project**
   ```bash
   cd /path/to/FinalProject
   ```

3. **Build Project**
   ```bash
   mvn clean install
   ```

4. **Generate Sample Data**
   ```bash
   mvn exec:java -Dexec.mainClass="com.fantasy.creatures.util.SampleDataGenerator"
   ```

5. **Run Application**
   ```bash
   mvn exec:java
   ```

6. **Verify Tests Pass**
   ```bash
   mvn test
   ```

---

## Development Tips

### Hot Reload (for development):
Most IDEs support hot reload. Just save your changes and re-run.

### Debugging:
- IntelliJ/Eclipse: Right-click → Debug
- Add breakpoints by clicking line numbers
- Step through code with F8 (over), F7 (into)

### Code Quality:
```bash
# Format code (if checkstyle plugin added)
mvn checkstyle:check

# Find bugs (if spotbugs plugin added)
mvn spotbugs:check
```

### Clean Build:
```bash
mvn clean compile test package
```

---

## Common Maven Commands

| Command | Description |
|---------|-------------|
| `mvn clean` | Delete target directory |
| `mvn compile` | Compile main source code |
| `mvn test-compile` | Compile test source code |
| `mvn test` | Run unit tests |
| `mvn package` | Create JAR file |
| `mvn install` | Install to local Maven repo |
| `mvn clean install` | Full clean build |
| `mvn dependency:tree` | Show dependency tree |
| `mvn exec:java` | Run main application |

---

## IDE-Specific Tips

### IntelliJ IDEA:
- **Import Project:** File → Open → Select `pom.xml`
- **Run Config:** Run → Edit Configurations → Add Application
  - Main class: `com.fantasy.creatures.ui.MainApplication`
- **Auto-import Maven:** Settings → Build → Build Tools → Maven → Auto-import

### Eclipse:
- **Import:** File → Import → Maven → Existing Maven Projects
- **Update Dependencies:** Right-click project → Maven → Update Project (Alt+F5)
- **Run:** Right-click MainApplication.java → Run As → Java Application

### VS Code:
- **Extensions:** Install "Extension Pack for Java"
- **Run:** Press F5 or use Run menu
- **Maven:** View → Command Palette → "Maven: Execute commands"

---

## Next Steps

After successful setup:

1. ✅ Run the application: `mvn exec:java`
2. ✅ Create some creatures using the menu
3. ✅ Test different features (filter, sort, abilities)
4. ✅ Save data to file
5. ✅ Run unit tests: `mvn test`
6. ✅ Review code and documentation
7. ✅ Generate sample data for demo
8. ✅ Export a text report

---

## Getting Help

If you encounter issues:

1. Check this document's Troubleshooting section
2. Review README.md for usage guidance
3. Check JavaDoc comments in source code
4. Verify Java and Maven versions
5. Try: `mvn clean install -U` (force update)
6. Check Maven logs for specific errors
7. Contact instructor or TA

---

## Additional Resources

- **Java Documentation:** https://docs.oracle.com/en/java/
- **Maven Guide:** https://maven.apache.org/guides/
- **JUnit 5 Documentation:** https://junit.org/junit5/docs/current/user-guide/
- **Gson Documentation:** https://github.com/google/gson/blob/master/UserGuide.md

---

**You're all set! Happy coding! 🚀**
