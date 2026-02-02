# 🎓 Attendance Tracking System (Java Swing)

## 🧠 Project Overview
This is a **Java Swing–based Attendance Tracking System** designed for college students across **8 semesters**.  
The system allows students to enter attendance, log in securely, update semester-wise records, and generate a complete attendance report with eligibility status.

---

## 🚀 Features
- Student registration with auto-generated password
- Login authentication
- Semester-wise attendance entry (8 semesters)
- Subject-wise attendance tracking
- Update attendance for any semester
- Complete attendance report
- Overall attendance percentage calculation
- Eligibility check (≥ 85%)

---

## 🛠️ Tech Stack
- Java
- Java Swing (GUI)
- AWT
- Collections Framework

---

## 📂 Project Structure
```
Attendance-Tracking-System/
├── AttendanceTrackingSystem.java
├── README.md
└── .gitignore
```

---

## ⚙️ How to Run

### Step 1: Compile
```
javac AttendanceTrackingSystem.java
```

### Step 2: Run
```
java AttendanceTrackingSystem
```

---

## 🔐 Login System
- **Register Number** → Username
- **Password** → Birth month (derived from DOB entered during registration)

Example:
- DOB: `15-03`
- Password: `march`

---

## 📊 Attendance Rules
- Attended classes ≤ Total classes
- Attendance percentage calculated per subject
- Overall eligibility:
  - ✅ Eligible if attendance ≥ 85%
  - ❌ Not Eligible otherwise

---

## 📈 Report Generation
The report displays:
- Semester
- Subject
- Classes attended
- Total classes
- Attendance percentage
- Overall attendance & eligibility status

---

## 🎯 Use Cases
- College mini project
- Java Swing practice
- Attendance management demo
- Academic evaluation

---

## 🔮 Future Enhancements
- File/database persistence
- Admin role
- PDF report export
- Improved UI styling
- Subject-wise color indicators

---

## 👤 Author
**Christy Dsouza**  
B.Tech CSE (AI & ML)  
Christ University, Bangalore

---

## 📜 License
This project is licensed under the **MIT License**.
