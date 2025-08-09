# Apartment Access & Visitor Registration System

## 📌 Overview
The **Apartment Access & Visitor Registration System** is a Java-based console application that helps manage residents, visitors, and admins in an apartment complex.  
It uses **Object-Oriented Programming (OOP)** concepts like **Encapsulation, Abstraction, Inheritance, and Polymorphism** to make the system modular and maintainable.

## 🎯 Features
- **Admin**:
  - View all residents and visitors
  - Manage visitor logs
- **Resident**:
  - Register new visitors
  - View visitor history
- **Visitor**:
  - Check visit details
  - Follow visitor limit rules (max 2 per day)
- **OOP Implementation**:
  - Encapsulation for secure data handling
  - Abstraction for clear role functionalities
  - Inheritance for shared behaviors
  - Polymorphism for flexible method usage

## 🛠️ Technologies Used
- **Language**: Java
- **Concepts**: OOP (Encapsulation, Inheritance, Abstraction, Polymorphism)
- **IDE**: Any Java-supported IDE (Eclipse, IntelliJ, VS Code)

## 🚀 How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/hariskn11/Apartment-Access-Visitor-Registration-System.git
   
   ```
2. Open the project in your preferred IDE.
3. Compile and run the `Main.java` file.

## 📂 Project Structure
```
src/com.apartment_system
├── Main.java              # Entry point of the application
├── Person.java            # Base class for Resident & Visitor
├── Resident.java          # Resident-specific logic
├── Visitor.java           # Visitor-specific logic
└── Admin.java             # Admin-specific logic
```

## 📖 Example Workflow
1. **Admin** logs in → Views all visitor records.
2. **Resident** logs in → Registers a new visitor.
3. System checks if daily visitor limit is reached.
4. Visitor details get stored for record-keeping.

## 🎯 Future Enhancements
- Add GUI interface
- Database integration (MySQL/SQLite)
- RFID or QR code visitor entry system

## 👤 Developed by
**Haris K N**  
Engineering Student | AI & Data Science | 
[LinkedIn: HARIS K N](https://www.linkedin.com/in/haris-k-n/)

---
💡 *This project is a demonstration of Java OOP concepts applied to a real-world scenario.*
