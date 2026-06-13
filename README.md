# Task Management Application

## Project Overview

This project is a Task Management Web Application developed using Node.js, Express.js, HTML, CSS, and JavaScript. It allows users to create, manage, complete, and delete tasks with different priority levels.

The project includes automated testing using Selenium WebDriver (JavaScript), Mocha, and Chai.

---

## Features

- Add new tasks
- Set task priority (High, Medium, Low)
- Mark tasks as completed
- Delete tasks
- Persistent task storage
- Automated UI and Functional Testing

---

## Project Structure

```text
WEB-TESTING-PROJECT
│
├── drivers/
│   └── chromedriver.exe
│
├── public/
│   └── index.html
│
├── reports/
│
├── test/
│   └── selenium-tests.js
│
├── app.js
├── package.json
├── package-lock.json
└── README.md
```

---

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
- Mocha
- Chai
- ChromeDriver

---

## Installation

Install dependencies:

```bash
npm install
```

---

## Run the Application

Start the server:

```bash
node app.js
```

Open:

```text
http://localhost:3000
```

---

## Run Selenium Tests

Open a new terminal and run:

```bash
npx mocha test/selenium-tests.js
```

or

```bash
npx mocha test/selenium-tests.js --timeout 60000
```

---

## Test Coverage

### UI Tests
- Home page loading
- Page title verification
- Form visibility verification

### Functional Tests
- Add task
- Empty task validation
- Priority selection
- Complete task
- Delete task

### Regression Tests
- Multiple operation sequence
- Form reset verification
- Data persistence after reload

---

## Prerequisites

- Node.js
- npm
- Google Chrome
- Compatible ChromeDriver

Check installation:

```bash
node -v
npm -v
```

---

## Author

Atharv Lokhande

## License

Educational Project
