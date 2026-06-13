# Task Management Application

## Project Overview

This project is a Task Management Web Application developed using Node.js, Express.js, HTML, CSS, and JavaScript. It allows users to create, manage, complete, and delete tasks with different priority levels.

The project includes automated testing using:
- Selenium WebDriver (JavaScript)
- Selenium WebDriver (Java)
- Mocha
- Chai

## Features

### Task Management
- Add new tasks
- Set task priority (High, Medium, Low)
- Mark tasks as completed
- Delete tasks
- Persistent task storage
- Responsive user interface

### Automated Testing
- UI Testing
- Functional Testing
- Regression Testing
- Browser Automation using Selenium WebDriver
- Java and JavaScript Selenium Test Support

## Technologies Used

### Frontend
- HTML5
- CSS3
- JavaScript

### Backend
- Node.js
- Express.js

### Testing
- Selenium WebDriver
- Selenium Java
- Mocha
- Chai
- ChromeDriver

## Prerequisites

- Node.js
- npm
- Java JDK 17 or higher
- Google Chrome Browser
- Compatible ChromeDriver

## Installation

```bash
npm install
```

## Running the Application

```bash
node app.js
```

Open:

http://localhost:3000

## Running Selenium JavaScript Tests

```bash
npx mocha test/selenium-tests.js
```

or

```bash
npx mocha test/selenium-tests.js --timeout 60000
```

## Running Selenium Java Tests

### Compile

Windows

```bash
javac -cp ".;selenium-java-4.36.0/*" TaskManagementTest.java
```

Linux/macOS

```bash
javac -cp ".:selenium-java-4.36.0/*" TaskManagementTest.java
```

### Run

Windows

```bash
java -cp ".;selenium-java-4.36.0/*" TaskManagementTest
```

Linux/macOS

```bash
java -cp ".:selenium-java-4.36.0/*" TaskManagementTest
```

## Test Coverage

### UI Tests
- Home page loading
- Page title verification
- Form visibility verification
- Application URL verification

### Functional Tests
- Add task
- Priority selection
- Complete task
- Delete task

### Regression Tests
- Multiple operation sequence
- Form reset verification
- Data persistence after reload

# Troubleshooting

## ChromeDriver Version Mismatch

Ensure the ChromeDriver version matches the installed Google Chrome browser version.

## Node Modules Missing

Install required packages:

```bash
npm install
npm install selenium-webdriver mocha chai
```

## Java Compilation Error

Verify Java installation:

```bash
java -version
javac -version
```

## Application Not Opening

Start the server:

```bash
node app.js
```

Then open:

```text
http://localhost:3000
```

## Selenium Test Not Running

Verify that:
- The application server is running.
- Chrome browser is installed.
- ChromeDriver path is configured correctly.
- Selenium libraries are available.

## Author

Atharv Lokhande

## License

Educational and Testing Purposes
