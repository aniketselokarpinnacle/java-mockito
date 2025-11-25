# JDK Installation Guide

## Problem
You have JRE (Java Runtime Environment) but Maven needs JDK (Java Development Kit) to compile code.

## Solutions

### Option 1: Install JDK via Chocolatey (Requires Admin)
1. **Open PowerShell or CMD as Administrator** (Right-click → Run as Administrator)
2. Run:
```bash
choco install openjdk11 -y
```
3. Restart your terminal
4. Verify:
```bash
javac -version
```

### Option 2: Download JDK Manually (Recommended)
1. Download JDK 11 from one of these:
   - **Eclipse Temurin (Recommended)**: https://adoptium.net/temurin/releases/?version=11
   - **Oracle JDK**: https://www.oracle.com/java/technologies/javase/jdk11-archive-downloads.html
   - **Microsoft Build of OpenJDK**: https://learn.microsoft.com/en-us/java/openjdk/download

2. Install the downloaded JDK

3. **Set JAVA_HOME** (Important!):
   - Open System Properties → Advanced → Environment Variables
   - Add new System Variable:
     - Name: `JAVA_HOME`
     - Value: `C:\Program Files\Eclipse Adoptium\jdk-11.0.XX` (or your JDK path)
   - Edit `Path` variable:
     - Add: `%JAVA_HOME%\bin`
   - **IMPORTANT**: Move JDK path ABOVE the JRE path in PATH

4. Restart terminal and verify:
```bash
java -version
javac -version
mvn -version
```

### Option 3: Use VS Code Java Extension (Easiest)
1. Install **Extension Pack for Java** in VS Code
2. VS Code will auto-detect or help you download JDK
3. Run tests directly in VS Code:
   - Open test file → Click "Run Test" above test methods
   - No Maven command needed!

## Quick Test After Installation
```bash
cd C:/Users/Aniket_Selokar/Documents/Projects/java-mokito-test-framework
mvn clean test
```

## Verify Your Setup
```bash
# Should show JDK version (not just JRE)
java -version

# Should work (this is the compiler)
javac -version

# Should show Maven with JDK path
mvn -version
```
