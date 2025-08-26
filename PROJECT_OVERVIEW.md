# Personal Library Management System - Project Overview

## Complete File Structure

```
PersonalLibraryManagement/
├── Book.java              # Book model class with properties and methods
├── LibraryManager.java    # Core business logic for library operations
├── User.java              # User model class (for future enhancements)
├── Library.java           # User interface and menu system
├── Main.java              # Application entry point
├── README.md              # Comprehensive documentation
├── run.bat                # Windows batch file for easy execution
├── run.sh                 # Linux/Mac shell script for easy execution
└── library_data.txt       # Data file (auto-created when you add books)
```

## Quick Start Guide

### For Windows Users:
1. Double-click `run.bat` 
   OR
2. Open Command Prompt, navigate to folder, type: `run.bat`

### For Linux/Mac Users:
1. Open Terminal, navigate to folder
2. Make script executable: `chmod +x run.sh`
3. Run: `./run.sh`

### Manual Compilation:
```bash
javac *.java
java Main
```

## Class Responsibilities

| Class | Purpose |
|-------|---------|
| **Book** | Represents a book with ID, title, author, genre, and issue status |
| **LibraryManager** | Handles all library operations (add, issue, return, search, etc.) |
| **User** | Represents library users (expandable for user management) |
| **Library** | Provides console interface and menu system |
| **Main** | Application entry point and error handling |

## Key Features Implemented

✅ **CRUD Operations**: Create, Read, Update, Delete books
✅ **File Persistence**: Data automatically saved to file
✅ **Search Functionality**: Search by title and author
✅ **Book Tracking**: Issue/return system with user names
✅ **Error Handling**: Input validation and exception handling
✅ **Statistics**: Library usage statistics
✅ **User Interface**: Clean, menu-driven console interface

## Resume-Ready Features

This project demonstrates:
- **Object-Oriented Programming** concepts
- **File I/O** operations in Java
- **Data persistence** without database
- **Error handling** and input validation
- **User interface** design principles
- **Code organization** and modularity
- **Documentation** and README creation

## Sample Data

The system will create sample data automatically, or you can add:
- Fiction books (novels, short stories)
- Non-fiction (biographies, technical books)
- Educational materials
- Reference books

## Expansion Ideas

For portfolio enhancement:
- Add GUI with Java Swing
- Integrate database (MySQL/SQLite)
- Add user authentication
- Implement due dates and fines
- Generate reports (PDF/Excel)
- Add book recommendations
- Implement book reservations