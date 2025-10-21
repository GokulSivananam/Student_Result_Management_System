# Student Result Management System

A simple Java application for managing student results using OOP concepts and CSV file storage.

## 🎯 **Features**

### **Admin Features:**
1. ✅ **Add Students** - Add student with roll number and name
2. ✅ **Add Marks** - Add marks for students in different subjects
3. ✅ **Add Subject** - Add new subjects to the system
4. ✅ **Update Student** - Update student information
5. ✅ **Update Marks** - Update student marks
6. ✅ **Update Subject** - Update subject information

### **Student Features:**
- ✅ **View Marks** - Students can view their marks by entering roll number

### **Data Storage:**
- ✅ **CSV Files** - All data stored in CSV format
- ✅ **Automatic Grade Calculation** - Grades calculated based on marks
- ✅ **Data Persistence** - Data saved across sessions

## 🏗️ **System Architecture**

### **Classes Created:**
1. **`Student.java`** - Student information (roll no, name)
2. **`Subject.java`** - Subject information (code, name, max marks)
3. **`Result.java`** - Student marks and grades
4. **`Admin.java`** - Admin operations (add, update)
5. **`StudentView.java`** - Student view operations
6. **`StudentResultSystem.java`** - Main menu system

### **OOP Concepts Used:**
- ✅ **Encapsulation** - Private variables with getter/setter methods
- ✅ **Inheritance** - Base classes for data entities
- ✅ **Polymorphism** - Method overriding and overloading
- ✅ **Abstraction** - Abstract data types for real-world entities

## 🚀 **How to Run**

### **Compile All Files:**
```bash
javac *.java
```

### **Run Main Application:**
```bash
java StudentResultSystem
```

### **Run Test Demo:**
```bash
java TestDemo
```

## 📋 **Menu System**

### **Main Menu:**
1. **Admin Login** - Access admin functions
2. **Student View** - Students can view their marks
3. **Exit** - Close the system

### **Admin Menu:**
1. **Add Student** - Add new student
2. **Add Marks to Student** - Add marks for student
3. **Add Subject** - Add new subject
4. **Update Student** - Update student information
5. **Update Marks** - Update student marks
6. **Update Subject** - Update subject information
7. **Back to Main Menu** - Return to main menu

## 📊 **Grade System**

- **A+**: 90-100 marks
- **A**: 80-89 marks
- **B+**: 70-79 marks
- **B**: 60-69 marks
- **C**: 50-59 marks
- **D**: 40-49 marks
- **F**: Below 40 marks

## 📁 **CSV Files Created**

### **students.csv:**
```csv
RollNo,Name
S001,John Smith
S002,Sarah Johnson
S003,Mike Wilson
```

### **subjects.csv:**
```csv
SubjectCode,SubjectName,MaxMarks
MATH101,Mathematics,100
PHYS101,Physics,100
ENG101,English,100
```

### **results.csv:**
```csv
RollNo,SubjectCode,Marks,Grade
S001,MATH101,85,A
S001,PHYS101,92,A+
S001,ENG101,78,B+
```

## 🎮 **Usage Examples**

### **Adding a Student:**
1. Run the system: `java StudentResultSystem`
2. Choose "Admin Login"
3. Choose "Add Student"
4. Enter Roll Number: S001
5. Enter Name: John Smith

### **Adding Marks:**
1. Choose "Add Marks to Student"
2. Enter Roll Number: S001
3. Enter Subject Code: MATH101
4. Enter Marks: 85

### **Viewing Student Results:**
1. Choose "Student View"
2. Enter Roll Number: S001
3. View the complete result report

## 🔧 **Technical Features**

- ✅ **Pure Java** - No external dependencies
- ✅ **OOP Design** - Object-oriented programming
- ✅ **CSV Storage** - Data persistence
- ✅ **Input Validation** - Marks validation (0-100)
- ✅ **Error Handling** - Try-catch blocks
- ✅ **Menu System** - User-friendly interface
- ✅ **Grade Calculation** - Automatic grade assignment

## 🎓 **Learning Outcomes**

This project demonstrates:
- **Java Basics** - Classes, objects, methods
- **OOP Concepts** - Encapsulation, inheritance, polymorphism
- **File Handling** - Reading and writing CSV files
- **Data Management** - CRUD operations
- **User Interface** - Menu-driven system
- **Data Validation** - Input checking and error handling

## ✅ **System Tested**

The system has been tested and all features work correctly:
- ✅ Student addition and management
- ✅ Subject addition and management
- ✅ Marks entry and grade calculation
- ✅ Update operations for all entities
- ✅ Student result viewing
- ✅ CSV file creation and management
- ✅ Data persistence across sessions

## 🚀 **Quick Start**

1. **Compile:** `javac *.java`
2. **Run Demo:** `java TestDemo` (see how it works)
3. **Run System:** `java StudentResultSystem`
4. **Follow Menus** to add students, subjects, and marks
5. **View Results** using student view option

The system is ready to use for managing student results with a simple, beginner-friendly interface!