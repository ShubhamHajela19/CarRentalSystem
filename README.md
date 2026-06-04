# Car Rental System

A Java car rental management system project built as an IntelliJ IDEA project. The codebase currently contains the domain model classes, menu definitions for admins and clients, a controller operation scaffold, and an initial database connection class.

The project is still under active development and does not yet include a complete runnable application flow.

## Project Structure

```text
CarRentalSystem/
├── src/
│   ├── Controller/
│   │   └── AddNewAdmin.java
│   └── Model/
│       ├── Admin.java
│       ├── Database.java
│       ├── Operation.java
│       ├── Rent.java
│       ├── car.java
│       ├── client.java
│       └── user.java
├── .gitignore
├── CarRentalSystem.iml
└── README.md
```

## Current Features

- User model hierarchy with a shared abstract `user` base class.
- Admin menu options for managing cars, admins, and rentals.
- Client menu options for viewing, renting, returning, and managing rentals.
- Car model with basic vehicle details and availability tracking.
- Rent model for rental records, timestamps, rental duration, totals, and status.
- Operation interface for controller actions.
- Add-new-admin controller scaffold.
- Database connection scaffold targeting a local MySQL database.

## Implemented Classes

### `Model.user`

Abstract base class for application users. It stores common user details:

- ID
- first name
- last name
- email
- phone number
- password

It also defines:

```java
public abstract void showList();
```

Each user type implements this method to print its available menu options.

### `Model.Admin`

Extends `user` and prints admin actions:

- Add new car
- View cars
- Update car
- Delete car
- Add new admin
- Show rents
- Quit

### `Model.client`

Extends `user` and prints client actions:

- View cars
- Rent car
- Return car
- Show my rents
- Edit my data
- Quit

### `Model.car`

Stores vehicle information:

- ID
- model
- color
- brand
- year
- price
- availability status

### `Model.Rent`

Represents a rental record. It stores:

- rental ID
- user
- car
- rental date and time
- rental duration in hours
- total amount
- rental status

Dates are formatted with:

```text
dd/MM/yyyy HH:mm:ss
```

### `Model.Database`

Contains the database connection configuration for a local MySQL database:

```text
jdbc:mysql://localhost/carrentalsystem
```

Current configured credentials:

```text
username: user
password: 1#2#3#
```

This class is intended to create a JDBC connection and expose a statement object for database operations.

### `Model.Operation`

Defines a common controller operation contract:

```java
void operation(Database database, Scanner s, user user);
```

Controller classes can implement this interface to perform actions with the database, scanner input, and active user.

### `Controller.AddNewAdmin`

Implements `Operation` and currently provides an empty scaffold for adding a new admin.

## Requirements

- Java JDK
- IntelliJ IDEA or another Java IDE
- MySQL Server, if working on database-backed functionality
- MySQL JDBC driver configured on the project classpath

## How to Open

1. Clone the repository.
2. Open the project folder in IntelliJ IDEA.
3. Configure the project JDK.
4. If using database functionality, create a local MySQL database named `carrentalsystem`.
5. Add the MySQL JDBC driver to the project dependencies.
6. Update the database username and password in `src/Model/Database.java` if needed.

## Current Limitations

- No `main` class or application entry point is implemented yet.
- The login flow is not implemented yet.
- Car CRUD operations are not implemented yet.
- Rental and return workflows are not implemented yet.
- `AddNewAdmin` is currently an empty controller scaffold.
- Database table schema and SQL operations are not included yet.
- Class names such as `user`, `client`, and `car` use lowercase names. Java convention recommends `User`, `Client`, and `Car`.
- `user` exposes `getEmail()` but does not yet include a `setEmail()` method.

## Suggested Next Steps

- Add a `Main` class to start the application.
- Fix package imports and compile errors as development continues.
- Implement controller operations for admin and client actions.
- Add SQL schema creation scripts for the MySQL database.
- Implement database read/write methods.
- Add validation for user input.
- Rename classes to follow Java naming conventions.
- Add automated tests for model and controller behavior.

## Status

This repository currently represents the model and controller scaffold phase of the car rental system.
