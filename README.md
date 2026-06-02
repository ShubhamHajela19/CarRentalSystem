# Car Rental System

A beginner Java project for a car rental management system. This project is currently in the early object-oriented design stage and follows this tutorial reference:

https://youtu.be/3lTxK8kLp0c?si=AXFiKocnd9h6VCZU

## Current Progress

The code written so far defines the basic classes needed for a car rental system:

- `user`: An abstract base class for system users.
- `Admin`: A user type with an admin menu.
- `client`: A user type for customers.
- `car`: A model class for storing car details.

At this stage, the project does not yet include the main application runner, login flow, car storage, booking/rental logic, or database/file persistence.

## Project Structure

```text
CarRentalSystem/
├── src/
│   ├── Admin.java
│   ├── car.java
│   ├── client.java
│   └── user.java
├── .gitignore
└── CarRentalSystem.iml
```

## Classes Implemented

### `user`

`user` is an abstract class that stores common user information:

- ID
- first name
- last name
- email
- phone number
- password

It also declares the abstract method:

```java
public abstract void showList();
```

This method is intended to be implemented differently by each user type.

### `Admin`

`Admin` extends `user` and implements `showList()` by printing admin menu options such as:

- Add new car
- View cars
- Update car
- Delete car
- Add new admin
- Show rents
- Quit

### `client`

`client` extends `user`. It currently overrides `getID()` and `showList()`, but the client menu is not implemented yet.

### `car`

`car` stores basic vehicle details:

- ID
- model
- color
- brand
- year
- price
- availability status

It includes getter and setter methods for these fields.

## Requirements

- Java JDK
- IntelliJ IDEA or any Java IDE

The project was created as an IntelliJ IDEA Java project.

## How to Open

1. Clone the repository.
2. Open the folder in IntelliJ IDEA.
3. Make sure the JDK is configured in project settings.
4. Continue development from the classes inside `src/`.

## Current Limitations

- No `main` method exists yet.
- No rental process is implemented yet.
- No list, array, database, or file storage is implemented yet.
- `client.showList()` is still empty.
- `user` has `getEmail()` but no `setEmail()` method yet.
- Class names such as `user`, `client`, and `car` use lowercase names. Java convention recommends `User`, `Client`, and `Car`.
- Admin menu numbering starts with `Add New Car` without showing `1.`.

## Next Development Steps

- Add a main class to start the application.
- Complete the client menu.
- Add email setter support in `user`.
- Rename classes using Java naming conventions.
- Add logic to store and manage cars.
- Add rental and return functionality.
- Add validation for user input.
- Add persistence using files or a database.

## Status

This repository currently represents the initial model/class setup phase of the car rental system.
