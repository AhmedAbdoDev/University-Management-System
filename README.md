# 🎓 University Management System (Java OOP)

A **console-based University Management System** built entirely with **Java OOP principles**, designed to simulate a real-world academic environment where **Students**, **Professors**, and **Courses** interact dynamically.

---

## 🚀 Project Overview

This project showcases the practical application of **Object-Oriented Programming (OOP)** in Java by managing users (students & professors), course registration, grading, and academic reporting — all through structured, modular, and reusable code.

It demonstrates core OOP principles like **Encapsulation**, **Inheritance**, **Polymorphism**, and **Interfaces** to create a realistic and scalable system.

---

## 🧩 Features

### 👨‍🎓 Student Features:
- 📝 **Register in courses**
- 📊 **View and calculate GPA**
- 📄 **View enrolled courses**
- 💬 **Receive grades from professors**

### 👩‍🏫 Professor Features:
- 📚 **Assign to courses**
- 🧮 **Enter student grades**
- 📋 **Generate course reports**

### 🧑‍💼 Admin Features:
- ➕ **Add students, professors, and courses**
- 🔍 **Search for students or courses**
- 🧾 **View full university data**

---

## 💻 How It Works

### 🧭 Example Console Menu:
```
=========================
University System
=================

1. Add Student
2. Add Professor
3. Add Course
4. Register Student in Course
5. Assign Professor to Course
6. Enter Grade
7. Generate Course Report
8. Show Student GPA
9. Exit
```

Each option triggers real-time actions like creating users, enrolling students, assigning professors, and generating GPA reports — all managed in memory through Java collections.

---
## 🧱 Project Structure

```

📦 University-Management-System/src
┣ 📜 Main.java
┣ 📜 University.java
┣ 📜 Person.java
┣ 📜 Student.java
┣ 📜 Professor.java
┣ 📜 Course.java
┣ 📜 Gradable.java
┣ 📜 Reportable.java

````

---

## 🧠 Concepts Applied

| Concept | Description |
|----------|--------------|
| **Encapsulation** | Private fields with getters/setters for data protection |
| **Inheritance** | `Student` and `Professor` inherit from `Person` |
| **Polymorphism** | Common behaviors overridden for different entities |
| **Abstraction** | Interfaces `Gradable` & `Reportable` define system contracts |
| **Composition** | `University` class manages lists of students, professors, and courses |
| **Collections** | Use of `ArrayList` for dynamic, in-memory data storage |

---

## 🛠️ Technologies Used
- ☕ **Java (JDK 24)**
- 💻 **IntelliJ IDEA / Eclipse**
- 🧩 **Core OOP Concepts**

---

## ⚙️ How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/AhmedAbdoDev/University-Management-System.git
   ```

2. Open the project in **IntelliJ IDEA** or **Eclipse**.
3. Compile and run `Main.java`.
4. Use the console menu to interact with the system.

---

## 🌟 Future Improvements

* 💾 Persist data using files or databases
* 🖥️ Add GUI using **JavaFX** or **Swing**
* 🌐 Expand roles (e.g., Admin Dashboard)
* 📊 Generate reports in `.txt` or `.pdf` format

---

### 👨‍💻 Author

**Ahmed Abd El-Latif Mostafa**

A passionate Java developer interested in building practical and educational systems with clean architecture and OOP design.

* [**GitHub**](https://github.com/AhmedAbdoDev)
* [**LinkedIn**](https://www.linkedin.com/in/3bkrenodev)
* [**Portfolio**](https://ahmedabdodev.github.io/Portfolio)

---

⭐ **If you like this project, don't forget to star the repo!**