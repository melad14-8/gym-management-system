# Gym Management System

A JavaFX desktop application for running a small gym: members, trainers, classes and payments.

## Features

- Login and account registration
- Dashboard with totals for members, trainers, classes and payments (NIS)
- Add, view and delete members, trainers, classes and payments
- Monthly, 3-month, 6-month and yearly subscriptions
- Input validation and confirmation messages
- Data saved to local text files, so no database is needed

## Tech stack

Java, JavaFX, FXML and NetBeans (Ant), organised as MVC.

| Package | Role |
|---|---|
| `model` | Data classes |
| `view` | FXML screens |
| `controller` | Screen logic |
| `data` | `FileManager`, which reads and writes the text files |

## Run

1. Install JDK 26 and the JavaFX 26 SDK.
2. Open the folder in NetBeans and make sure a JavaFX library named `javaFx25` exists (or point the project to your own).
3. If your SDK is not in `C:\Program Files\Java\javafx-sdk-26`, edit the `--module-path` VM option in the project properties.
4. Run the project and sign in with the demo account `admin` / `123`.

## Known limitations

This is a learning project. Passwords are stored as plain text, and "Forgot password" shows them on screen, so do not use real passwords.
