# Student Management System (Java + JDBC)

## Description
A console-based Student Management System developed using Core Java and JDBC with MySQL. The application performs CRUD operations such as adding, viewing, updating, and deleting student records. It follows a layered architecture using DAO, Service, Model, and Controller packages for better code organization.

## Project Structure

```
Student-Management-System-Java-JDBC
│
├── src
│   ├── com.studentapp.dao
│   ├── com.studentapp.main
│   ├── com.studentapp.model
│   └── com.studentapp.util
│
├── README.md
└── .gitignore
```

## Technologies Used
- Java
- JDBC
- MySQL
- Eclipse IDE

## Features
- Add Student
- View Students
- Update Student
- Delete Student
- Search Student
## Operations Performed

In this project, I implemented a console-based **Student Management System** using Java, JDBC, and MySQL. The application allows users to manage student records through a menu-driven interface.

The following operations were successfully performed:

- **Add Student** – Allows the user to enter student details such as Name, Age, Email, Course, and Marks, and store them in the database.
- **View Students** – Displays all student records in a tabular format including ID, Name, Age, Email, Course, and Marks.
- **Update Student (by ID)** – Updates the details of a student using their unique ID.
- **Delete Student (by ID)** – Removes a student record from the database.
- **Search Student (by ID)** – Finds and displays a specific student using their ID.
- **Count Number of Students** – Shows the total number of students stored in the database.

These operations demonstrate the implementation of **CRUD (Create, Read, Update, Delete) functionality** using Java and JDBC with a MySQL database.

## Sample Output

```
===== STUDENT MANAGEMENT SYSTEM =====

1. Add Student
2. View Students
3. Update Student (by ID)
4. Delete Student (by ID)
5. Search Student (by ID)
6. Count Number of Students
7. Exit

Enter your choice: 1

Enter Name: bharath
Enter Age: 25
Enter Email: bharath@gmail.com
Enter Course: java
Enter Marks: 95

Student added successfully
```

### Student Records

```
ID | NAME       | AGE | EMAIL                | COURSE | MARKS
---------------------------------------------------------------
1  | Madhulika  | 20  | madhulika@gmail.com  | Java   | 89
2  | Navya      | 21  | navyachinika@gmail.com | Python | 99
3  | Janani     | 22  | janani@edu.in        | Blockchain | 99
6  | Manju      | 25  | manju@gmail.com      | Java   | 99
7  | Bharath    | 25  | bharath@gmail.com    | Java   | 95



---

## 📖 Learning Outcomes

Through this project, I practiced:

- Java OOP concepts
- JDBC database connectivity
- CRUD operations
- Layered project architecture
- Git and GitHub project management

---

## 👨‍💻 Author

**Manjunatha K**  
B.Tech CSE Student  
Aspiring Java Developer
```
