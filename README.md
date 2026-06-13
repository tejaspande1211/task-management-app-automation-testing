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

## Project Structure

```text
WEB-TESTING-PROJECT
├── drivers/
├── public/
├── reports/
├── selenium-java-tests/
├── test/
├── app.js
├── package.json
├── package-lock.json
└── README.md
```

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
- Java JDK 17+
- Google Chrome
- ChromeDriver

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

Windows:

```bash
javac -cp ".;selenium-java-4.36.0/*" TaskManagementTest.java
```

Linux/macOS:

```bash
javac -cp ".:selenium-java-4.36.0/*" TaskManagementTest.java
```

### Run

Windows:

```bash
java -cp ".;selenium-java-4.36.0/*" TaskManagementTest
```

Linux/macOS:

```bash
java -cp ".:selenium-java-4.36.0/*" TaskManagementTest
```

## Test Coverage

### UI Tests
- Home page loading
- Page title verification
- Application URL verification
- Form visibility verification

### Functional Tests
- Add task
- Priority selection
- Complete task
- Delete task

### Regression Tests
- Multiple operation sequence
- Form reset verification
- Data persistence after reload