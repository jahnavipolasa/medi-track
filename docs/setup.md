# Setup Instructions

## Complete Setup Guide for Hospital Management System

---

## Prerequisites

### Required Software

#### 1. Java Development Kit (JDK)

**Minimum version:** JDK 8  
**Recommended version:** JDK 11 or higher

**Check if installed:**
```bash
java -version
javac -version
```

**Expected output:**
```
java version "11.0.x" or higher
javac 11.0.x
```

**Installation:**

**Windows:**
1. Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
2. Run installer
3. Add to PATH:
    - System Properties → Environment Variables
    - Add `JAVA_HOME` = `C:\Program Files\Java\jdk-11`
    - Add to `PATH` = `%JAVA_HOME%\bin`

**macOS:**
```bash
# Using Homebrew
brew install openjdk@11

# Add to shell profile (~/.zshrc or ~/.bash_profile)
export JAVA_HOME=$(/usr/libexec/java_home -v 11)
export PATH=$JAVA_HOME/bin:$PATH
```

**Linux (Ubuntu/Debian):**
```bash
sudo apt update
sudo apt install openjdk-11-jdk

# Verify
java -version
```

**Linux (RHEL/CentOS):**
```bash
sudo yum install java-11-openjdk-devel
```

---

#### 2. Text Editor / IDE (Optional but Recommended)

**Options:**
- **IntelliJ IDEA** (Recommended for Java)
- **Eclipse**
- **VS Code** with Java extensions
- **Sublime Text**
- **Notepad++** (Windows)
- **vim/nano** (Linux/Mac)

---

#### 3. Terminal/Command Prompt

**Windows:**
- Command Prompt
- PowerShell
- Git Bash (recommended)

**macOS/Linux:**
- Built-in Terminal

---

## Project Structure Setup

### Step 1: Create Project Directory

**Final structure should be:**
```
medi-track/
├── entity/
├── service/
├── util/
├── exception/
├── constants/
└── docs/
```

---

### Step 3: Place Files in Correct Locations

**Root directory files:**
```bash
# These stay in hospital-management-system/
Main.java
CSVUtil.java
PersistenceHandler.java
README.md
```

**Entity package files:**
```bash
# Move to hospital-management-system/entity/
mv Appointment.java entity/
mv AppointmentStatus.java entity/
mv Bill.java entity/
mv BillSummary.java entity/
mv Doctor.java entity/
mv Gender.java entity/
mv Patient.java entity/
mv Person.java entity/
mv Specialization.java entity/
mv Type.java entity/
```

**Service package files:**
```bash
# Move to hospital-management-system/service/
mv AppointmentService.java service/
mv BillGenerationService.java service/
mv BillSummaryGenerationService.java service/
```

**Util package files:**
```bash
# Move to hospital-management-system/util/
mv DataStore.java util/
mv IdGenerator.java util/
mv Validator.java util/
```

**Exception package files:**
```bash
# Move to hospital-management-system/exception/
mv AppointmentFoundNotException.java exception/
mv InvalidDataException.java exception/
```

**Constants package files:**
```bash
# Move to hospital-management-system/constants/
mv Constants.java constants/
```

---

### Step 4: Verify Directory Structure

```bash
# Run this command from hospital-management-system/
tree .
```

**Expected output:**
```
.
├── Main.java
├── constants/
│   └── Constants.java
├── entity/
│   ├── Appointment.java
│   ├── AppointmentStatus.java
│   ├── Bill.java
│   ├── BillSummary.java
│   ├── Doctor.java
│   ├── Gender.java
│   ├── Patient.java
│   ├── Person.java
│   ├── Specialization.java
│   └── Type.java
├── exception/
│   ├── AppointmentFoundNotException.java
│   └── InvalidDataException.java
├── service/
│   ├── AppointmentService.java
│   ├── BillGenerationService.java
│   └── BillSummaryGenerationService.java
└── util/
    ├── DataStore.java
    ├── IdGenerator.java
    └── Validator.java
    ├── CSVUtil.java
    ├── PersistenceHandler.java
```

---

#### IntelliJ IDEA:

1. Open IntelliJ IDEA
2. **File → New → Project from Existing Sources**
3. Select `medi-track` folder
4. Choose "Create project from existing sources"
5. Keep clicking Next (default settings)
6. **Right-click on project → Add Framework Support → None needed**
7. **Build → Build Project** (Ctrl+F9)
8. **Run → Run 'Main'**

---

#### Eclipse:

1. Open Eclipse
2. **File → New → Java Project**
3. Project name: `medi-track`
4. Uncheck "Use default location"
5. Browse to your project folder
6. **Finish**
7. **Project → Build Project**
8. **Right-click Main.java → Run As → Java Application**

---

#### VS Code:

1. Install Java Extension Pack
2. **File → Open Folder**
3. Select `medi-track`
4. VS Code auto-detects Java project
5. Press **F5** to run

---

**Expected output:**
```
╔════════════════════════════════════════════════════════╗
║     HOSPITAL MANAGEMENT SYSTEM - WELCOME               ║
╚════════════════════════════════════════════════════════╝

════════════════════════════════════════════════════════
                    MAIN MENU
════════════════════════════════════════════════════════
1.  Doctor Management
2.  Patient Management
3.  Appointment Management
4.  Billing
5.  Data Management (Import/Export)
6.  Search Operations
7.  Save All Data
8.  Exit
════════════════════════════════════════════════════════
Enter your choice:
```

---

### Step 3: Test Basic Functionality

**Quick test:**
1. Enter `1` (Doctor Management)
2. Enter `2` (View All Doctors)
3. Should show "No doctors found" (if empty)
4. Enter `6` (Back to Main Menu)
5. Enter `8` (Exit)

**Success!** System is working.

---

**Setup complete!** You're ready to use the Hospital Management System.

---