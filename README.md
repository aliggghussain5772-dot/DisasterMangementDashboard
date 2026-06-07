Disaster Management Dashboard

Project Description

Disaster Management Dashboard is a Java Swing-based desktop application developed to manage and monitor disaster-related reports. The system allows users to enter disaster information including location, disaster type, severity level, affected people, status, and description. The application provides input validation, exception handling, and an easy-to-use graphical user interface.

The project demonstrates the use of Java Swing components, event handling, object-oriented programming concepts, and JUnit testing for validation methods.

Features

- Add disaster reports
- Select disaster type and severity
- Track disaster status
- Input validation for all fields
- Exception handling
- Reset form functionality
- Exit application
- User-friendly GUI

Technologies Used

- Java
- Java Swing
- Eclipse IDE
- JUnit 4

Project Structure

DisasterManagementSystem

 src
    disaster
       DisasterMD.java
       DisasterMDTest.java
 README.md

Setup Instructions

Prerequisites

- Java JDK 8 or later
- Eclipse IDE

Installation


1. Open Eclipse IDE.
2. Create a new Java Project.
3. Create a package named "disaster".
4. Add the source code file "DisasterMD.java".
5. Add the test file "DisasterMDTest.java".
6. Configure JUnit 4:
   - Right-click Project
   - Build Path → Add Libraries
   - Select JUnit
   - Choose JUnit 4
   - Finish
7 Save all files.

Running the Application

1. Right-click "DisasterMD.java".
2. Select Run As → Java Application.
3. The Disaster Management Dashboard window will open.

Running JUnit Tests

1. Right-click "DisasterMDTest.java".
2. Select Run As → JUnit Test.
3. Verify that all test cases pass successfully.

Validation Rules

- Location cannot be empty.
- Affected People must be numeric.
- Affected People must be greater than zero.
- Disaster Type must be selected.
- Severity must be selected.
- Status must be selected.
- Description cannot be empty.


- Object-Oriented Programming
- Unit Testing using JUnit
- Software Quality Assurance Practices

- Screenshot of test
<img width="1157" height="662" alt="image" src="https://github.com/user-attachments/assets/6bdcca00-41e3-4e42-a6ef-776809eb491e" />
 Screenshot of GUI
<img width="602" height="605" alt="Screenshot 2026-06-07 172512" src="https://github.com/user-attachments/assets/e0d981aa-0ee8-4ddc-9a8e-2b12311a9ab1" />

