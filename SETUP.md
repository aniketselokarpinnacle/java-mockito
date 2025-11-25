# Setup Instructions

## Maven Installation

You have Java installed but Maven is missing. Here are ways to install it:

### Option 1: Using Chocolatey (Recommended for Windows)
```bash
# If you have Chocolatey installed
choco install maven

# After installation, restart your terminal
```

### Option 2: Manual Installation
1. Download Maven from: https://maven.apache.org/download.cgi
2. Extract to `C:\Program Files\Apache\maven`
3. Add to System PATH:
   - Open System Properties → Environment Variables
   - Add `C:\Program Files\Apache\maven\bin` to PATH
   - Restart terminal

### Option 3: Using VS Code Extension
Install the "Extension Pack for Java" from VS Code marketplace which includes Maven support.

## Alternative: Run Tests in VS Code (No Maven Required)

1. Install "Extension Pack for Java" in VS Code
2. Open any test file (e.g., `UserServiceBasicTest.java`)
3. Click "Run Test" or "Debug Test" above each test method
4. Use the Testing view in the sidebar

## Verify Installation
```bash
mvn -version
```

You should see Maven version information.
