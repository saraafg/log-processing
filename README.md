# 🧾 Log Processing Tool (Java)

A lightweight **Java application** that reads log files, extracts method names and execution durations, and generates a detailed statistical summary (minimum, maximum, average, and count) for each method.

---

## 🚀 Features
- 📂 Reads one or multiple log files  
- 🔍 Extracts method names and durations using **regular expressions**  
- 📊 Calculates **minimum, maximum, average, and count** per method  
- 🧩 Modular design — easy to extend with new actions or parsing modes  
- 💯 Pure Java — **no external libraries or dependencies**

---

## 🧠 Architecture Overview

| Class | Description |
|--------|-------------|
| **Main** | Entry point of the application. Defines file paths and runs the processor. |
| **LogFileProcessor** | Coordinates reading log files, extracting data, and executing actions. |
| **Extractor** | Uses regex patterns to extract method names and duration values. |
| **FileReader** | Reads multiple files and returns them as input streams. |
| **SummaryAction** | Calculates summary statistics (min, max, average, count) per method. |

---

## 📁 Project Structure
```plaintext
logProcessing/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── org/
│   │           └── example/
│   │               ├── Action.java
│   │               ├── Extractor.java
│   │               ├── FileReader.java
│   │               ├── LogFileProcessor.java
│   │               ├── SummaryAction.java
│   │               └── Main.java
│   └── resources/
│       └── sample-log.txt
├── .gitignore
├── README.md
└── pom.xml
```

---

## ⚙️ How to Compile and Run

### 🧩 Option 1 — Command Line (No Build Tool)

**1️⃣ Compile all Java files**
```bash
javac -d out src/main/java/org/example/*.java
```

**2️⃣ Run the application**
```bash
java -cp out org.example.Main
```

> ⚠️ Tip: Make sure the file path in `Main.java` (inside the `filePaths` list) points to a valid log file on your system.

---

### ☕ Option 2 — Using Maven (Recommended)

If your project includes a `pom.xml`, you can use Maven to build and run it easily:

**Compile the project:**
```bash
mvn compile
```

**Run the application:**
```bash
mvn exec:java -Dexec.mainClass="org.example.Main"
```

---

## 🧪 Example Input / Output

**Sample log file (`sample-log.txt`):**
```
2025-01-01 10:00:00 method='login' duration='120'
2025-01-01 10:00:02 method='getUser' duration='40'
2025-01-01 10:00:05 method='login' duration='90'
```

**Program Output:**
```
Summary:
Method: login, Min: 90, Max: 120, Count: 2, Average: 105.00
Method: getUser, Min: 40, Max: 40, Count: 1, Average: 40.00
```

---

## 🧰 Technologies Used
- **Language:** Java 17+  
- **Libraries:** None (uses standard Java `regex`, `stream`, and `io` APIs)  
- **Build Tool:** Maven *(optional)*  

---

## 🧩 Possible Enhancements
- 🗓️ Add filtering by date range or log level  
- 🪶 Support multiple log formats (JSON, XML, CSV)  
- ⚙️ Add command-line argument parsing for input file paths and options  
- 📤 Export summaries as CSV or JSON reports  
- ✅ Add automated tests with **JUnit**  


---

## 👤 Author
**Sara Ghofrani**  
📧 sara.ghofrani81@gmail.com  
🌐 [GitHub](https://github.com/saraafg) • [LinkedIn](https://linkedin.com/in/sara-ghofrani)

---

⭐ **If you found this project useful, please give it a star on GitHub!**
