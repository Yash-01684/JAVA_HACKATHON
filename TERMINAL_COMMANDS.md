# 📖 Terminal Commands Guide - Data Analysis Toolkit

## 🚀 Quick Start

### Step 1: Navigate to Project Directory
```bash
cd C:\Users\pctch\temp_pct
```

### Step 2: Compile the Code
```bash
javac -d . src/main/java/com/toolkit/**/*.java
```

### Step 3: Run the Program

---

## 🎯 Two Ways to Use the Toolkit

### **Option 1: Interactive Mode (Recommended for Beginners)**

Simply run:
```bash
java com.toolkit.Main
```

**What happens:**
1. The program loads `C:\Users\pctch\temp_pct\dataset.csv` automatically
2. A menu appears with 7 operations
3. You select an operation by typing a number (1-7)
4. You enter column names when prompted
5. Results are displayed and saved to `C:\Users\pctch\temp_pct\analysis.txt`

**Example Session:**
```
$ java com.toolkit.Main

Dataset loaded successfully from C:\Users\pctch\temp_pct\dataset.csv
Available columns: col1, col2, col3

==================================================
     DATA ANALYSIS TOOLKIT - SELECT OPERATION
==================================================
1. Sum        - Calculate sum of values
2. Average    - Calculate average of values
3. Variance   - Calculate variance of values
4. Filter     - Count values above threshold
5. Correlation - Calculate correlation coefficient
6. Covariance  - Calculate covariance
7. Regression  - Calculate regression slope
8. Exit       - Exit the program
==================================================

Select operation (1-7) or 8 to exit: 1
Enter columns to analyze (comma-separated): col1, col2, col3

[Results displayed...]
Results appended to C:\Users\pctch\temp_pct\analysis.txt
```

---

### **Option 2: Command-Line Mode (For Automation)**

Run with operation and columns as arguments:
```bash
java com.toolkit.Main <operation> <column1> [<column2> ...]
```

---

## 📊 Available Operations

### **1. Sum** - Add all values in a column
**Interactive:** Select `1`  
**Command:** `java com.toolkit.Main sum <column>`

**Examples:**
```bash
# Single column
java com.toolkit.Main sum col1

# Multiple columns
java com.toolkit.Main sum col1 col2 col3
```

**What it does:** Adds up all numbers in the column(s)

---

### **2. Average** - Calculate the mean
**Interactive:** Select `2`  
**Command:** `java com.toolkit.Main avg <column>`

**Examples:**
```bash
# Single column
java com.toolkit.Main avg col1

# Multiple columns
java com.toolkit.Main avg col1 col2 col3
```

**What it does:** Calculates the average (mean) of all values

---

### **3. Variance** - Measure data spread
**Interactive:** Select `3`  
**Command:** `java com.toolkit.Main variance <column>`

**Examples:**
```bash
# Single column
java com.toolkit.Main variance col1

# Multiple columns
java com.toolkit.Main variance col1 col2 col3
```

**What it does:** Measures how spread out the data is

---

### **4. Filter** - Count values above threshold
**Interactive:** Select `4`  
**Command:** `java com.toolkit.Main filter <column>`

**Examples:**
```bash
# Single column
java com.toolkit.Main filter col1

# Multiple columns
java com.toolkit.Main filter col1 col2 col3
```

**What it does:** Counts how many values are greater than the average

---

### **5. Correlation** - Find relationship between two columns
**Interactive:** Select `5`  
**Command:** `java com.toolkit.Main correlation <column1> <column2>`

**Examples:**
```bash
# Compare two columns
java com.toolkit.Main correlation col1 col2
java com.toolkit.Main correlation col1 col3
```

**What it does:** Measures how closely two columns are related (-1 to +1)
- **+1** = Perfect positive relationship
- **0** = No relationship
- **-1** = Perfect negative relationship

**⚠️ Important:** Requires exactly 2 columns!

---

### **6. Covariance** - Measure joint variability
**Interactive:** Select `6`  
**Command:** `java com.toolkit.Main covariance <column1> <column2>`

**Examples:**
```bash
# Compare two columns
java com.toolkit.Main covariance col1 col2
java com.toolkit.Main covariance col2 col3
```

**What it does:** Measures how two columns vary together

**⚠️ Important:** Requires exactly 2 columns!

---

### **7. Regression** - Calculate slope (trend)
**Interactive:** Select `7`  
**Command:** `java com.toolkit.Main regression <column1> <column2>`

**Examples:**
```bash
# Calculate slope between two columns
java com.toolkit.Main regression col1 col2
java com.toolkit.Main regression col2 col3
```

**What it does:** Calculates the slope of the relationship (trend line)
- **Positive slope** = As column1 increases, column2 increases
- **Negative slope** = As column1 increases, column2 decreases

**⚠️ Important:** Requires exactly 2 columns!

---

## 📝 Complete Examples

### Example 1: Basic Statistics
```bash
# Calculate sum, average, and variance for all columns
java com.toolkit.Main sum col1 col2 col3
java com.toolkit.Main avg col1 col2 col3
java com.toolkit.Main variance col1 col2 col3
```

### Example 2: Relationship Analysis
```bash
# Find relationships between columns
java com.toolkit.Main correlation col1 col2
java com.toolkit.Main covariance col1 col2
java com.toolkit.Main regression col1 col2
```

### Example 3: Batch Analysis
```bash
# Run all operations in sequence
java com.toolkit.Main sum col1 col2 col3
java com.toolkit.Main avg col1 col2 col3
java com.toolkit.Main variance col1 col2 col3
java com.toolkit.Main filter col1 col2 col3
java com.toolkit.Main correlation col1 col2
java com.toolkit.Main covariance col1 col2
java com.toolkit.Main regression col1 col2
```

### Example 4: View Results
```bash
# View all analysis results
cat C:\Users\pctch\temp_pct\analysis.txt
```

---

## 🔍 Understanding Your Data

### Check Available Columns
When you run the program, it shows:
```
Available columns: col1, col2, col3
```

### View Your Input Data
```bash
cat C:\Users\pctch\temp_pct\dataset.csv
```

### View Analysis Results
```bash
cat C:\Users\pctch\temp_pct\analysis.txt
```

---

## ⚠️ Common Errors & Solutions

### Error: "Column 'xyz' not found"
**Solution:** Check available columns and use exact names (case-sensitive)

### Error: "correlation requires exactly 2 columns"
**Solution:** Correlation, covariance, and regression need 2 columns:
```bash
# ✅ Correct
java com.toolkit.Main correlation col1 col2

# ❌ Wrong
java com.toolkit.Main correlation col1
```

### Error: "Unknown analyzer type"
**Solution:** Use correct operation names:
- `sum` (not `Sum` or `SUM`)
- `avg` (not `average` or `Average`)
- `variance` (not `var`)
- `filter`
- `correlation`
- `covariance`
- `regression`

---

## 🎓 Quick Reference Card

| Operation | Command | Columns Needed |
|-----------|---------|----------------|
| Sum | `java com.toolkit.Main sum col1` | 1 or more |
| Average | `java com.toolkit.Main avg col1` | 1 or more |
| Variance | `java com.toolkit.Main variance col1` | 1 or more |
| Filter | `java com.toolkit.Main filter col1` | 1 or more |
| Correlation | `java com.toolkit.Main correlation col1 col2` | Exactly 2 |
| Covariance | `java com.toolkit.Main covariance col1 col2` | Exactly 2 |
| Regression | `java com.toolkit.Main regression col1 col2` | Exactly 2 |

---

## 💡 Tips for Beginners

1. **Start with Interactive Mode**
   - Run `java com.toolkit.Main` without arguments
   - Follow the menu prompts
   - Easiest way to learn!

2. **Check Your Data First**
   - View `C:\Users\pctch\temp_pct\dataset.csv` to see column names
   - Make sure your data has numbers (not text)

3. **Single vs Multiple Columns**
   - Operations 1-4: Can use 1 or more columns
   - Operations 5-7: Must use exactly 2 columns

4. **Results Are Saved Automatically**
   - All results go to `C:\Users\pctch\temp_pct\analysis.txt`
   - Previous results are kept (not overwritten)

5. **Column Names Matter**
   - Use exact column names from your CSV
   - Case-sensitive (col1 ≠ Col1)

---

## 🚀 Advanced Usage

### Create a Batch Script
Save this as `analyze_all.sh`:
```bash
#!/bin/bash
cd C:\Users\pctch\temp_pct
java com.toolkit.Main sum col1 col2 col3
java com.toolkit.Main avg col1 col2 col3
java com.toolkit.Main variance col1 col2 col3
java com.toolkit.Main filter col1 col2 col3
java com.toolkit.Main correlation col1 col2
java com.toolkit.Main covariance col1 col2
java com.toolkit.Main regression col1 col2
cat C:\Users\pctch\temp_pct\analysis.txt
```

Make it executable and run:
```bash
chmod +x analyze_all.sh
./analyze_all.sh
```

---

## 📚 Need More Help?

- **Interactive Mode:** Best for learning and exploring
- **Command Mode:** Best for automation and scripts
- **View Results:** `cat C:\Users\pctch\temp_pct\analysis.txt` to see all saved results

---

## ✅ Quick Test

Try this to verify everything works:
```bash
# 1. Compile
javac -d . src/main/java/com/toolkit/**/*.java

# 2. Run interactive mode
java com.toolkit.Main

# 3. Select option 1 (Sum)
# 4. Enter: col1, col2, col3
# 5. View results in C:\Users\pctch\temp_pct\analysis.txt
cat C:\Users\pctch\temp_pct\analysis.txt
```

---

**Happy Analyzing! 📊**

