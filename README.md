<<<<<<< HEAD
# Employee Management System

A web-based Employee Management System built with Java and Spring Boot. It provides basic CRUD operations for maintaining employee records in a MySQL database.

## Technologies Used

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- MySQL
- Thymeleaf
- HTML
- Bootstrap
- Maven

## Features

- Add an employee
- View the employee list
- Update employee details
- Delete an employee
- Persist employee records in MySQL

Each employee record contains a first name, last name, and email address.

## Project Structure

```text
src/main/java/in/sp/main/
├── EmployeeManagementSystemApplication.java
├── controller/
│   └── EmployeeController.java
├── entities/
│   └── Employee.java
├── repository/
│   └── EmployeeRepository.java
└── service/
    ├── EmployeeService.java
    └── EmployeeServiceImpl.java

src/main/resources/
├── application.properties
└── templates/
    ├── index.html
    ├── new_employee.html
    └── update_employee.html
```

## Prerequisites

- JDK 17 or later
- MySQL Server
- IntelliJ IDEA, Eclipse, or another Java IDE
- Maven (or use the included Maven Wrapper)

## Setup and Run

1. Clone the repository:

   ```bash
   git clone YOUR_REPOSITORY_URL
   cd Employee_Management_System
   ```

2. Create the database in MySQL:

   ```sql
   CREATE DATABASE EMS;
   ```

3. Set your database environment variables before starting the application.

   **Windows PowerShell:**

   ```powershell
   $env:DB_USERNAME="root"
   $env:DB_PASSWORD="your_mysql_password"
   ```

   **macOS/Linux:**

   ```bash
   export DB_USERNAME="root"
   export DB_PASSWORD="your_mysql_password"
   ```

   Replace the example username/password with your own local MySQL credentials. Do not commit real credentials to GitHub.

4. Run the application from the project directory:

   ```bash
   ./mvnw spring-boot:run
   ```

   On Windows, use:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   Alternatively, import the project as a Maven project in your IDE and run `EmployeeManagementSystemApplication.java`.

5. Open the application:

   http://localhost:3032

## Database Configuration

The database URL, username, and password are read from environment variables. The default database URL points to a local MySQL instance and the `EMS` database.

Hibernate is configured with `ddl-auto=update`, so it updates the table schema when the application starts. For production deployments, use a managed schema migration approach instead.

## Author

Om Salve
=======
# Employee-Management-System
Employee Management System using Java, Spring Boot,  MySQL, REST APIs and Thymeleaf .
>>>>>>> e5c50b39048920dc348f0e6840f24a0db5a53270
