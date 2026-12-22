# Hospital Management System

A console-based Hospital Management System developed in **Java** using **JDBC** and **MySQL**. It is designed to manage patient records, display doctor information, and book appointments through a command-line menu.

> **Status:** Learning project. The source files have been organized, but the known code issues below still need to be fixed before the application can be considered fully functional.

## Features represented in the source

- Add a patient record.
- View patient records.
- View doctor records.
- Attempt to book an appointment after checking patient/doctor IDs and doctor availability.

## Technology Stack

- Java (the original Eclipse project was configured for Java 22)
- JDBC
- MySQL
- MySQL Connector/J

## Repository Structure

```text
Hospital-Management-System/
├── README.md
├── .gitignore
├── database/
│   └── hospital.sql
├── screenshots/
│   └── .gitkeep
└── src/
    ├── module-info.java
    └── com/
        └── learnJDBC/
            ├── HospitalManagementSystem.java
            ├── Patient.java
            ├── Doctor.java
            ├── Connection.java
            └── StatementJDBC.java
```

- `src/` contains Java source files.
- `database/hospital.sql` creates the database and tables expected by the SQL queries in the application.
- `screenshots/` is reserved for genuine screenshots after the application is running.
- `.gitignore` excludes compiled output, IDE metadata, and local secrets.

## Database Setup

1. Start your MySQL server.
2. Open MySQL Workbench or a MySQL command-line client.
3. Run the SQL script at `database/hospital.sql`.

The script creates the `hospital` database and the following tables:

- `patients`: `id`, `name`, `age`, `gender`
- `doctors`: `id`, `name`, `specialization`
- `appointments`: `id`, `patient_id`, `doctor_id`, `appointment_date`

It also inserts two sample doctor records. The current appointment schema allows one appointment per doctor per date.

## Configure the Database Connection

The current connection settings are inside `HospitalManagementSystem.java`. Before running the application, update the URL, username, and password for your local MySQL setup.

**Security:** The original source contains a hard-coded database password. Replace it with environment-based configuration before pushing any real credentials to GitHub. Never publish your actual password.

Example values to use as a starting point:

```java
String URL = "jdbc:mysql://localhost:3306/hospital";
String Username = System.getenv("DB_USERNAME");
String Password = System.getenv("DB_PASSWORD");
```

Ensure MySQL Connector/J is available on your Java classpath or module path. The original Eclipse project referred to a JAR using a local Windows path, so that machine-specific reference was intentionally not carried into this portable folder structure.

## Run

The source is organized in a plain Java project layout. To run it:

1. Install a JDK compatible with the project.
2. Set up MySQL and run `database/hospital.sql`.
3. Add MySQL Connector/J to the classpath/module path.
4. Configure the database credentials.
5. Compile and run `com.learnJDBC.HospitalManagementSystem` from your IDE or Java build environment.

## Java and JDBC Concepts

- Classes and constructors
- JDBC database connections
- `PreparedStatement`
- `ResultSet`
- SQL `INSERT` and `SELECT` statements
- Console input using `Scanner`

## Known Issues to Fix

The repository has been reorganized; the application logic has **not** been silently rewritten. The uploaded source contains these issues:

1. `HospitalManagementSystem.nextInt()` always returns `0`, so the menu choice is not read from the console.
2. `Patient.getPatientByID()` returns `true` even when the patient is not found.
3. `Doctor.getDoctorByID()` queries the `patients` table rather than the `doctors` table, and its not-found branch also returns `true`.
4. The appointment booking method has misplaced braces / output logic, which can print an incorrect availability message.
5. The original Java source contains a hard-coded database password; replace it before publishing credentials.
6. The original `TestJDBC.java` file in the uploaded archive was not valid readable Java source (it contained binary ZIP data), so it has been excluded from this cleaned structure.
7. `Connection.java` is an empty starter class, and `StatementJDBC.java` only loads the JDBC driver. They may be removed if they are not needed.

## Future Improvements

- Correct menu input handling and input validation.
- Fix patient and doctor ID lookup methods.
- Correct appointment availability and booking flow.
- Use try-with-resources to close JDBC resources.
- Add update and delete operations.
- Improve exception handling and user-facing error messages.
- Add actual application screenshots to `screenshots/` after testing.

## Author

**Nihal Reddy**
