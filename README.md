# Student Management System

A simple Java console application for managing student records using Hibernate ORM and MySQL. The application provides CRUD (Create, Read, Update, Delete) operations on student data.

## Features

* Insert a new student
* Find a student by ID
* Update student details
* Delete a student
* Display all students
* Persistent storage using MySQL and Hibernate

## Technologies Used

* Java
* Hibernate ORM
* MySQL
* Maven
* Eclipse IDE

## Project Structure

```
src/main/java
│
├── com.example.studentmanagement
│   ├── App.java
│   ├── Student.java
│   ├── StudentDAO.java
│   └── Utility.java
│
src/main/resources
│   └── hibernate.cfg.xml
```

## Student Attributes

| Field  | Type   |
| ------ | ------ |
| id     | int    |
| name   | String |
| email  | String |
| course | String |
| age    | int    |

## CRUD Operations

### Insert Student

Adds a new student record to the database.

### Find Student

Retrieves a student by ID.

### Update Student

Updates student details.

### Delete Student

Removes a student from the database.

### Display All Students

Displays all records stored in the database.

## Database Configuration

Database: `sample`

```xml
<property name="hibernate.connection.driver_class">
    com.mysql.cj.jdbc.Driver
</property>

<property name="hibernate.connection.url">
    jdbc:mysql://localhost:3306/sample
</property>

<property name="hibernate.connection.username">
    root
</property>

<property name="hibernate.connection.password">
    admin
</property>

<property name="hibernate.hbm2ddl.auto">
    update
</property>
```

## Menu

```
1. Insert
2. Find
3. Update
4. Delete
5. DisplayAll
6. Exit
```

## Sample Output

```
1.Insert
2.Find
3.Update
4.Delete
5.DisplayAll
6.Exit

Enter your Choice: 1

Enter Id: 101
Enter Name: Raju
Enter Email: raju@gmail.com
Enter Course: CSE
Enter Age: 20

Student enrolled successfully.
```

## Author

**Kanthula Raju**
Class: CSD-B
Roll No: 23B81A6794

## Future Enhancements

* Search students by name
* Pagination support
* GUI using JavaFX/Swing
* REST API using Spring Boot
* Validation and exception handling

## License

This project is developed for learning purposes.
