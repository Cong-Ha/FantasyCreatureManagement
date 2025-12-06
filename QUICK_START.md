# Quick Start Guide

## Fantasy Creature Management System - Get Started in 5 Minutes!

---

## Prerequisites Check

Before starting, verify you have:

```bash
java -version    # Should be 11 or higher
mvn -version     # Should be 3.6 or higher
```

If not installed, see `SETUP_INSTRUCTIONS.md`

---

## 🚀 Quick Start (3 Steps)

### Step 1: Navigate to Project
```bash
cd /Users/uzomaki/Documents/Dunwoody/Fall2025/ApplicationDesignOne/JavaClassWork/FinalProject
```

### Step 2: Build Project
```bash
mvn clean install
```

### Step 3: Run Application
```bash
mvn exec:java
```

**That's it! You're running!** 🎉

---

## 📝 First Time Usage

When the application starts:

1. You'll see a welcome banner
2. Choose option **1** to add your first creature
3. Select **1** for Dragon
4. Enter:
   - Name: `Smaug`
   - Age: `500`
   - Element: `1` (Fire)
5. Your dragon is created! 🐉

Try these next:
- Option **2**: View all creatures
- Option **8**: Execute abilities (multi-threaded demo!)
- Option **9**: View statistics
- Option **10**: Save your creatures
- Option **0**: Exit

---

## 🧪 Run Tests

Verify everything works:

```bash
mvn test
```

You should see:
```
Tests run: 100+, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## 📊 Generate Sample Data

Want to see the system with data already loaded?

```bash
mvn exec:java -Dexec.mainClass="com.fantasy.creatures.util.SampleDataGenerator"
```

This creates `sample_creatures.json` with 10 creatures.

Then load it:
1. Run the main app: `mvn exec:java`
2. Choose option **11** (Load Data)
3. Enter filename: `sample_creatures.json`
4. Done! Now you have 10 creatures to explore

---

## 🎯 Try These Features

### Create Different Creatures
- **Dragon**: Fire, Ice, Lightning, Poison, or Earth
- **Unicorn**: Set purity level (affects healing power)
- **Phoenix**: Set max resurrections (immortality!)

### Use Filters
- Filter by creature type
- Filter by age range (e.g., 200-800 years)
- Filter by level
- Search by name

### Sort Options
- By name (A-Z or Z-A)
- By age (youngest/oldest first)
- By level (lowest/highest first)
- By type (Dragon/Phoenix/Unicorn)

### Execute Abilities (Multi-threading!)
- All creatures execute abilities simultaneously
- Watch the parallel processing in action
- See mana consumption for each creature

### Statistics
- Average age of all creatures
- Average level
- Type distribution (how many of each type)
- Total count

---

## 📁 File Operations

### Save Your Creatures
1. Option **10** - Save Data
2. Choose default file (y) or custom filename
3. File saved as JSON with automatic backup!

### Load Creatures
1. Option **11** - Load Data
2. Choose file to load
3. All creatures loaded into memory

### Export Report
1. Option **12** - Export Text Report
2. Enter filename (e.g., `my_creatures.txt`)
3. Get a formatted text report!

---

## 🐛 Troubleshooting

### "mvn: command not found"
Install Maven: See `SETUP_INSTRUCTIONS.md`

### "java: command not found"
Install Java JDK 11+: See `SETUP_INSTRUCTIONS.md`

### Tests failing?
```bash
mvn clean test
```

### Compilation errors?
```bash
mvn clean compile
```

### Want fresh start?
```bash
mvn clean
rm creatures.json
mvn install
```

---

## 📖 More Information

- **Full Documentation**: See `README.md`
- **Setup Details**: See `SETUP_INSTRUCTIONS.md`
- **Project Details**: See `PROJECT_SUMMARY.md`

---

## 🎓 Learning Path

**Beginner Path:**
1. Run the application
2. Create 1 of each creature type
3. View them all
4. Try filtering by type
5. Execute abilities
6. Save your creatures

**Intermediate Path:**
1. Generate sample data
2. Load sample data
3. Try all filter options
4. Try all sort options
5. Update creature attributes
6. View statistics
7. Export a report

**Advanced Path:**
1. Review the source code
2. Understand the OOP principles
3. Run unit tests
4. Modify creature attributes
5. Add experience to level up creatures
6. Test resurrection with Phoenix
7. Test healing with Unicorn

---

## 💡 Pro Tips

1. **Save Often**: Use option 10 to save your creatures
2. **Load on Start**: The app asks if you want to load data
3. **Multi-threading**: Option 8 shows parallel processing
4. **Statistics**: Option 9 shows comprehensive stats
5. **IDs**: Use creature numbers (1, 2, 3) not full IDs
6. **Validation**: The app validates all inputs automatically
7. **Backup**: Files are backed up automatically when overwritten

---

## 🎮 Fun Things to Try

### Create an Army
- Add 5 Fire Dragons
- Add 5 Ice Dragons
- View distribution statistics

### Level Up
- Create a creature
- Update it (option 4)
- Gain experience (option 3)
- Watch it level up!

### Resurrection Test
- Create a Phoenix with 3 resurrections
- Note its ID
- Use option 4 to damage it to 0 health
- Use Phoenix's rebirth ability
- It comes back to life! 🔥

### Healing Test
- Create a Unicorn
- Damage it (reduce health)
- Use Divine Healing ability
- Health restored!

### Multi-threading Demo
- Add 10+ creatures
- Execute all abilities (option 8)
- Watch them all run in parallel!

---

## 📋 Menu Quick Reference

| Option | Feature |
|--------|---------|
| 1 | Add Creature |
| 2 | View All |
| 3 | View Details |
| 4 | Update |
| 5 | Delete |
| 6 | Filter |
| 7 | Sort |
| 8 | Execute Abilities |
| 9 | Statistics |
| 10 | Save |
| 11 | Load |
| 12 | Export Report |
| 0 | Exit |

---

## ✅ Quick Validation

After setup, verify everything works:

```bash
# 1. Check file structure
find src -name "*.java" | wc -l
# Expected: 14 files

# 2. Compile
mvn compile
# Expected: BUILD SUCCESS

# 3. Run tests
mvn test
# Expected: All tests pass

# 4. Run application
mvn exec:java
# Expected: Welcome banner appears
```

All green? You're ready to go! 🚀

---

## 🎯 Assignment Checklist

Before submission:

- [ ] Run all tests: `mvn test`
- [ ] Create sample creatures
- [ ] Test all menu options
- [ ] Save creatures to file
- [ ] Load creatures from file
- [ ] Export a text report
- [ ] Take screenshots of each feature
- [ ] Review code for comments
- [ ] Create submission ZIP
- [ ] Push to GitHub
- [ ] Submit on Canvas

---

## 🆘 Need Help?

1. Check `README.md` for detailed documentation
2. Check `SETUP_INSTRUCTIONS.md` for installation help
3. Check `PROJECT_SUMMARY.md` for project details
4. Review JavaDoc comments in source code
5. Run tests to verify functionality
6. Contact instructor or TA

---

**Happy creature managing! 🐉🦄🔥**

*Time to complete quick start: ~5 minutes*
*Time to explore all features: ~30 minutes*
*Time to master the system: ~1 hour*
