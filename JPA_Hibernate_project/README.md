# JPA Hibernate Employee Project

## About the Project

This is a basic Java classroom project demonstrating the use of **JPA (Jakarta Persistence)** with **Hibernate** and a **MySQL** database.

The project contains an `Employee` entity and a `Client` class that uses JPA's `EntityManager` to retrieve an employee record by its primary key.

## Technologies Used

- Java
- Jakarta Persistence (JPA)
- Hibernate ORM
- MySQL
- MySQL JDBC Driver
- Eclipse IDE project structure

## Project Structure

```text
JPA_Hibernate_project/
├── src/
│   ├── com/
│   │   └── demo/
│   │       ├── Client.java
│   │       └── Employee.java
│   └── META-INF/
│       └── persistence.xml
├── .classpath
└── .project
```

## Files Explained

### `Employee.java`

- Defines the `Employee` entity.
- Uses `@Entity` to mark the class as a JPA entity.
- Uses `@Id` on `empid` as the primary key.
- Contains employee fields: `empid`, `empname`, `empsal`, and `empadd`.
- Includes constructors, getters, setters, and a `toString()` method.

### `Client.java`

- Contains the `main()` method.
- Creates an `EntityManagerFactory` using the persistence-unit name `rushi`.
- Creates an `EntityManager`.
- Begins a transaction.
- Uses `entity.find(Employee.class, 100)` to retrieve the employee whose ID is `100`.
- Prints the retrieved object and commits the transaction.

The sample `persist()` insertion code is present but commented out in the current source.

### `persistence.xml`

- Defines the persistence unit named `rushi`.
- Configures Hibernate as the JPA provider.
- Registers `com.demo.Employee` as an entity.
- Contains the MySQL JDBC connection settings and Hibernate properties.

## Database Configuration

The current configuration expects a local MySQL database named `Hibernate`.

Before running the project:

1. Make sure MySQL is installed and running.
2. Create the database:

   ```sql
   CREATE DATABASE Hibernate;
   ```

3. Open `src/META-INF/persistence.xml`.
4. Set the JDBC URL, MySQL username, and password to match your local MySQL setup.
5. Ensure the MySQL JDBC driver and the project's JPA/Hibernate dependencies are available in the project.

**Security note:** Do not upload real database passwords or other credentials to a public GitHub repository. Replace any local password with a placeholder before committing the file, and use your own local configuration when running the project.

## How to Run

1. Import the project into Eclipse as an existing project.
2. Check that the required Jakarta Persistence, Hibernate, and MySQL Connector/J dependencies are configured.
3. Create the `Hibernate` database in MySQL.
4. Update the database connection details in `persistence.xml`.
5. Run `com.demo.Client` as a Java application.
6. The application attempts to retrieve the employee with ID `100` and prints the result.

If employee ID `100` does not exist, `find()` returns `null`.

## Concepts Practised

- JPA and ORM fundamentals
- Entity classes and entity annotations
- Primary-key mapping
- Persistence unit configuration
- `EntityManagerFactory`
- `EntityManager`
- Database transactions
- `persist()` (shown as commented sample code)
- `find()` (used by the current application)

## Learning Context

This repository contains a classroom practice project created while learning JPA and Hibernate under the guidance of Sathya Sir.
