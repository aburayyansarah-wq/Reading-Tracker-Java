# Reading Tracker 📚

A desktop application built with Java Swing and MySQL to help users manage their personal book collections and track their reading progress.

## About the Project

Reading Tracker is a simple book management system that allows users to create accounts, manage their own books, and monitor their reading progress through an interactive graphical user interface.

The project was developed as a practical application of Java programming, GUI development, and database connectivity.

## Features

- **User Login:** Securely access a personal reading collection.
- **Book Management:** Add, view, edit, and delete books.
- **Reading Progress Tracking:** Record the number of pages read for each book.
- **Reading Statistics:** View total books, currently reading books, and completed books.
- **Personal Collections:** Each user has their own books and reading statistics.
- **Database Integration:** Store user information and book data using MySQL.
- **Graphical User Interface:** User-friendly interface developed with Java Swing.

## Technologies Used

- Java
- Java Swing
- MySQL
- JDBC
- Visual Studio Code

## Database Structure

The application uses a MySQL database named `reading_tracker`.

### Users Table
Stores user account information.

- `user_id`
- `username`
- `password`

### Books Table
Stores book information and reading progress.

- `book_id`
- `book_name`
- `total_pages`
- `read_pages`
- `date_added`
- `user_id`

Each book is associated with a specific user through a foreign key relationship.

## Screenshots

### Login Screen
<p align="center">
  <img src="screenshots/login1.png" width="40%">
  <img src="screenshots/login2.png" width="40%">
</p>

### Home Screen
<p align="center">
  <img src="screenshots/home1.png" width="40%">
</p>

### Add/Edit Book
<p align="center">
  <img src="screenshots/book1.png" width="30%">
  <img src="screenshots/book2.png" width="30%">
  <img src="screenshots/book3.png" width="30%">
  <img src="screenshots/book4.png" width="30%">
</p>
<p align="center">
  <img src="screenshots/book5.png" width="30%">
  <img src="screenshots/book6.png" width="30%">
  <img src="screenshots/book7.png" width="30%">
</p>

### Book List
<p align="center">
  <img src="screenshots/list1.png" width="30%">
  <img src="screenshots/list2.png" width="30%">
  <img src="screenshots/list3.png" width="30%">
  <img src="screenshots/list4.png" width="30%">
</p>


## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- MySQL Server
- MySQL Connector/J JDBC Driver
- Visual Studio Code or another Java IDE

### Installation

1. Clone or download this repository.
2. Create a MySQL database named `reading_tracker`.
3. Create the required `users` and `books` tables.
4. Configure the database connection in `DBConnection.java`.
5. Add the MySQL JDBC driver to the project.
6. Run `LoginScreen.java` to start the application.

## Learning Objectives

This project helped practice:

- Object-Oriented Programming in Java
- Java Swing GUI development
- Database connectivity using JDBC
- SQL queries and relational database design
- CRUD operations (Create, Read, Update, Delete)
- Managing user-specific data

## Author

Sarah Adel Abu Rayyan 
