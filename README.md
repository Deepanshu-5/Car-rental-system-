# Car Rental System

This is a simple console-based Java car rental system using JDBC and MySQL.

## Project Structure

- `src/model/` - entity classes for User, Car, Booking
- `src/dao/` - data access objects for database operations
- `src/service/` - business logic and validation
- `src/util/` - database connection helper
- `src/main/` - application entry point
- `sql/schema.sql` - MySQL table creation script

## Database Setup

1. Create the database and tables by running `sql/schema.sql` in your MySQL environment.
2. Update `src/util/DBConnection.java` with your MySQL connection URL, username, and password.

## Run the Project

1. Compile all Java classes from the `src` folder.
2. Run `main.CarRentalApp`.
 or 
1. open run.bat file 
2. run this file 

Example commands from project root:

```cmd
javac -d bin src\util\DBConnection.java src\model\*.java src\dao\*.java src\service\*.java src\main\CarRentalApp.java
java -cp bin;path\to\mysql-connector-java.jar main.CarRentalApp
```

Make sure the MySQL driver JAR is available on the classpath.
