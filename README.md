# Personal Library Management System

A comprehensive Java console application for managing a personal book collection. This system allows users to add, search, issue, return, and manage books in a simple and efficient way.

## Features

- **Book Management**: Add, remove, and display books
- **Book Issuing**: Issue books to users and track who has borrowed them
- **Book Returns**: Return books and update availability status
- **Search Functionality**: Search books by title or author name
- **Data Persistence**: Automatically saves and loads library data from file
- **Statistics**: View library statistics (total, available, issued books)
- **User-Friendly Interface**: Clean console-based menu system

## Project Structure

```
PersonalLibraryManagement/
├── Book.java              # Book model class
├── LibraryManager.java    # Core library operations
├── User.java              # User model class
├── Library.java           # Main user interface
├── Main.java              # Application entry point
├── README.md              # This file
└── library_data.txt       # Data file (created automatically)
```

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- Any text editor or IDE (VS Code, IntelliJ IDEA, Eclipse, etc.)
- Command line/terminal access

## How to Compile and Run

### Method 1: Using Command Line

1. **Open Terminal/Command Prompt**
2. **Navigate to the project directory**
   ```bash
   cd path/to/PersonalLibraryManagement
   ```

3. **Compile all Java files**
   ```bash
   javac *.java
   ```

4. **Run the application**
   ```bash
   java Main
   ```

### Method 2: Using an IDE

1. **Open your preferred IDE** (IntelliJ IDEA, Eclipse, VS Code)
2. **Create a new Java project**
3. **Add all the .java files to the src folder**
4. **Run the Main.java file**

## How to Use the System

### 1. Starting the Application
- Run the program using `java Main`
- You'll see the welcome screen and main menu

### 2. Main Menu Options

#### **1. Add New Book**
- Select option 1
- Enter Book ID (unique number)
- Enter Book Title
- Enter Author Name
- Enter Genre
- Book will be added to the library

#### **2. Display All Books**
- Select option 2
- Shows all books in the library with their status

#### **3. Display Available Books**
- Select option 3
- Shows only books that are currently available for borrowing

#### **4. Issue Book**
- Select option 4
- View available books
- Enter the Book ID you want to issue
- Enter the name of the person borrowing the book
- Book status will be updated to "Issued"

#### **5. Return Book**
- Select option 5
- Enter the Book ID being returned
- Book status will be updated to "Available"

#### **6. Search by Title**
- Select option 6
- Enter full or partial book title
- System will display matching books

#### **7. Search by Author**
- Select option 7
- Enter full or partial author name
- System will display books by that author

#### **8. Remove Book**
- Select option 8
- View all books
- Enter Book ID to remove
- Confirm removal (books that are issued cannot be removed)

#### **9. Show Statistics**
- Select option 9
- View total, available, and issued book counts

#### **10. Exit**
- Select option 0 to exit the application

## Sample Usage Workflow

### Adding Your First Books
1. Run the program
2. Choose "1. Add New Book"
3. Add some sample books:
   ```
   Book ID: 101
   Title: The Great Gatsby
   Author: F. Scott Fitzgerald
   Genre: Fiction
   ```

### Issuing a Book
1. Choose "4. Issue Book"
2. View available books
3. Enter Book ID: 101
4. Enter User Name: John Doe
5. Book is now issued to John Doe

### Returning a Book
1. Choose "5. Return Book"
2. Enter Book ID: 101
3. Book is now available again

## Data Storage

- The system automatically saves all data to `library_data.txt`
- Data is loaded when the program starts
- No manual file management required
- Data format: `ID,Title,Author,Genre,IsIssued,IssuedTo`

## Features for Resume

This project demonstrates:

- **Object-Oriented Programming**: Classes, objects, encapsulation
- **File I/O Operations**: Reading from and writing to files
- **Error Handling**: Try-catch blocks and input validation
- **Data Structures**: ArrayList for managing collections
- **User Interface Design**: Console-based menu system
- **Data Persistence**: Automatic save/load functionality
- **Search Algorithms**: Linear search implementation
- **Software Architecture**: Separation of concerns, modular design

## Possible Enhancements

- Add GUI using Java Swing
- Database integration (MySQL, SQLite)
- User authentication and multiple user support
- Book categories and advanced filtering
- Due date tracking and fine calculation
- Report generation (PDF, Excel)
- Book reservation system

## Troubleshooting

### Common Issues

1. **"javac is not recognized"**
   - Ensure JDK is installed and PATH is set correctly

2. **"Class not found"**
   - Make sure all .java files are in the same directory
   - Compile all files using `javac *.java`

3. **Data not saving**
   - Check file permissions in the directory
   - Ensure the program has write access

4. **NumberFormatException**
   - Enter only numeric values for Book IDs
   - The system will show an error message for invalid input

## Contact

For questions or issues, please refer to the code comments or modify the system according to your needs.

---

**Note**: This is a console-based application perfect for demonstrating Java programming skills on a resume. The modular design makes it easy to extend and modify.
