📚 Library Management System (Console - Java)

A complete console-based Library Management System built using pure Java.
Designed for academic submissions and practical demonstrations.

⭐ Features

Book management (add, search, list, categorize)

Student management (add, validate, track borrow history)

Borrow & Return system with:

Due dates

Automatic fine calculation

Overdue tracking

Search by:

Title

Author

ISBN

Category / Sub-category

Pagination system (10 books per page)

Complete transaction logs

Most borrowed books report

Fine summary and total outstanding fines

Data saved automatically using serialized files (persistence)

📁 Folder Structure
Library-Management-Console/
│
├── src/
│   ├── Main.java
│   ├── Library.java
│   ├── Book.java
│   ├── User.java
│   └── Transaction.java
│
├── data/                   # Automatically created at runtime
│   ├── books.dat
│   ├── users.dat
│   └── txns.dat
│
├── screenshots/            # Project screenshots
│
├── .gitignore
└── README.md

🚀 How to Run
Compile
javac -d out src/*.java

Run
java -cp out Main

🔧 Notes

To reset the library to default seed data, delete the data/ folder (it re-creates automatically).

.gitignore prevents unnecessary files (compiled class files, data files) from being uploaded.

Works on Windows, Linux, and macOS — only Java is required.

👤 Author
Abhishek Nayak