# 🚀 Quick Start Guide

## For General Users - 3 Simple Steps

### Step 1: Compile the Code
```bash
cd /Users/deepandee/Desktop/PCT_JAVA_HACKATHON
javac -d . src/main/java/com/toolkit/**/*.java
```

### Step 2: Run the Program
```bash
java com.toolkit.Main
```

### Step 3: Follow the Menu
- Select a number (1-7) for the operation you want
- Enter column names when asked
- View results on screen and in `analysis.txt`

---

## 📋 All Available Commands

### Single Column Operations (1-4)
```bash
java com.toolkit.Main sum col1 col2 col3
java com.toolkit.Main avg col1 col2 col3
java com.toolkit.Main variance col1 col2 col3
java com.toolkit.Main filter col1 col2 col3
```

### Two Column Operations (5-7)
```bash
java com.toolkit.Main correlation col1 col2
java com.toolkit.Main covariance col1 col2
java com.toolkit.Main regression col1 col2
```

---

## 📊 View Results
```bash
cat analysis.txt
```

---

## ❓ Need Help?
See `TERMINAL_COMMANDS.md` for detailed instructions.

