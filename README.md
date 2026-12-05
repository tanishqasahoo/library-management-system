[README.md](https://github.com/user-attachments/files/35825301/README.md)
# Library Management System

A console-based Library Management System built with **Java** and **MySQL** (JDBC). It lets a librarian manage books and members, issue and return books, and view overdue reports from a simple menu.

## Features

- Add new books
- View all books
- Search for a book
- Register members
- Issue a book to a member
- Return a book
- Overdue books report

## Tech Stack

- Java (JDK 17+)
- JDBC with MySQL Connector/J
- MySQL (Workbench)
- IntelliJ IDEA

## Project Structure

```
LibraryMS/
├── src/
│   ├── Main.java      # Console menu
│   ├── BookDAO.java   # Database operations
│   └── ...
├── schema.sql         # Database and table creation script
└── README.md
```

## Setup

1. **Clone the repo**
   ```
   git clone https://github.com/tanishqasahoo/library-management-system.git
   ```
2. **Create the database**: open MySQL Workbench and run `schema.sql`.
3. **Add your credentials**: in `BookDAO.java`, set your MySQL username and password:
   ```java
   private static final String USER = "root";
   private static final String PASSWORD = "your_password";
   ```
4. **Add the MySQL connector**: download MySQL Connector/J and add the JAR to the project libraries (IntelliJ: File → Project Structure → Libraries → +).
5. **Run** `Main.java`.

## Screenshots
![Menu](libraryscreenshots/menu.png)
![Issue book](libraryscreenshots/issue.png)
![Overdue report](libraryscreenshots/overdue.png)


## Author

Tanishqa Sahoo
