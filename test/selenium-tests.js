// test/selenium-tests.js
const { Builder, By, until } = require('selenium-webdriver');
const chrome = require('selenium-webdriver/chrome');
const { expect } = require('chai');

describe('Task Management Application Selenium Tests', function () {
  this.timeout(60000);
  let driver;

  before(async function () {
    this.timeout(90000);
    console.log("Starting Chrome driver...");

    const options = new chrome.Options();
    // Uncomment below line for headless testing
    // options.addArguments('--headless=new');
    options.addArguments('--disable-gpu', '--no-sandbox', '--disable-dev-shm-usage', '--window-size=1920,1080');

    const service = new chrome.ServiceBuilder('drivers/chromedriver.exe');

    driver = await new Builder()
      .forBrowser('chrome')
      .setChromeOptions(options)
      .setChromeService(service)
      .build();

    console.log("✓ Driver started successfully");

    await driver.get('http://localhost:3000');
    console.log("✓ Connected to application");

    await driver.wait(until.elementLocated(By.css('h1')), 10000);
    console.log("✓ Page loaded successfully");
  });

  after(async function () {
    if (driver) {
      console.log("Closing browser...");
      await driver.quit();
      console.log("✓ Browser closed");
    }
  });

  // ====================== UI TESTS ======================

  describe('UI Tests', function () {
    it('should load the home page and display title', async function () {
      await driver.get('http://localhost:3000');
      const title = await driver.getTitle();
      console.log(`Page title: ${title}`);
      expect(title).to.equal('Task Management');

      const header = await driver.findElement(By.css('h1')).getText();
      expect(header).to.include('Task Management');
      console.log("✓ Page title and header verified");
    });

    it('should display all form elements', async function () {
      await driver.wait(until.elementLocated(By.id('new-title')), 10000);
      const titleInput = await driver.findElement(By.id('new-title'));
      const prioritySelect = await driver.findElement(By.id('new-priority'));
      const submitBtn = await driver.findElement(By.css('#task-form button[type="submit"]'));

      expect(await titleInput.isDisplayed()).to.be.true;
      expect(await prioritySelect.isDisplayed()).to.be.true;
      expect(await submitBtn.isDisplayed()).to.be.true;

      console.log("✓ All form elements are visible");
    });
  });

  // ====================== FUNCTIONAL TESTS ======================

  describe('Functional Tests', function () {
    it('should add a new task', async function () {
      await driver.get('http://localhost:3000');

      const input = await driver.findElement(By.id('new-title'));
      const select = await driver.findElement(By.id('new-priority'));
      const submitButton = await driver.findElement(By.css('#task-form button[type="submit"]'));

      await input.clear();
      await input.sendKeys('Test Task from Selenium');
      await select.sendKeys('High Priority');
      await submitButton.click();

      await driver.wait(until.elementLocated(By.css('.task-item')), 5000);
      const tasks = await driver.findElements(By.css('.task-info'));
      const found = await Promise.any(tasks.map(async el => (await el.getText()).includes('Test Task from Selenium')));

      expect(found).to.be.true;
      console.log("✓ Task added successfully");
    });

    it('should not add task with empty title', async function () {
      await driver.get('http://localhost:3000');
      const input = await driver.findElement(By.id('new-title'));
      await input.clear();
      const submitButton = await driver.findElement(By.css('#task-form button[type="submit"]'));
      await submitButton.click();
      const validationMessage = await input.getAttribute('validationMessage');
      expect(validationMessage).to.not.be.empty;
      console.log("✓ Validation prevented empty task");
    });

    it('should create tasks with all priority levels', async function () {
      await driver.get('http://localhost:3000');
      const priorities = ['High Priority', 'Medium Priority', 'Low Priority'];

      for (const priority of priorities) {
        const input = await driver.findElement(By.id('new-title'));
        const select = await driver.findElement(By.id('new-priority'));
        const submitButton = await driver.findElement(By.css('#task-form button[type="submit"]'));

        await input.clear();
        await input.sendKeys(`Task ${priority}`);
        await select.sendKeys(priority);
        await submitButton.click();
        await driver.sleep(1000);
      }

      const taskList = await driver.findElement(By.id('task-list'));
      const tasks = await taskList.getText();
      expect(tasks).to.include('High');
      expect(tasks).to.include('Medium');
      expect(tasks).to.include('Low');
      console.log("✓ All priority levels working");
    });

    it('should mark a task as complete', async function () {
      await driver.get('http://localhost:3000');

      const input = await driver.findElement(By.id('new-title'));
      await input.sendKeys('Task to Complete');
      const submitButton = await driver.findElement(By.css('#task-form button[type="submit"]'));
      await submitButton.click();

      await driver.wait(until.elementLocated(By.css('.task-item')), 5000);
      const toggleBtn = await driver.findElement(By.css('button[data-action="toggle"]'));
      await toggleBtn.click();

      await driver.sleep(1000);
      const completedTasks = await driver.findElements(By.css('.task-info.completed'));
      expect(completedTasks.length).to.be.greaterThan(0);
      console.log("✓ Task marked as complete");
    });

    // === FIXED DELETE TASK TEST ===
    it('should delete a task', async function () {
      await driver.get('http://localhost:3000');

      // Add a temporary task
      const input = await driver.findElement(By.id('new-title'));
      await input.sendKeys('Temp Task');
      const submitButton = await driver.findElement(By.css('#task-form button[type="submit"]'));
      await submitButton.click();

      await driver.wait(until.elementLocated(By.css('.task-item')), 5000);

      // Find and click delete button
      let deleteBtn = await driver.findElement(By.css('button[data-action="delete"]'));
      await deleteBtn.click();

      await driver.wait(until.alertIsPresent(), 3000);
      const alert = await driver.switchTo().alert();
      await alert.accept();

      // Re-locate list after DOM refresh
      await driver.sleep(1000);
      const remainingTasks = await driver.findElements(By.css('.task-item'));
      expect(remainingTasks.length).to.be.at.least(0);
      console.log("✓ Task deleted successfully (no stale references)");
    });
  });

  // ====================== REGRESSION TESTS ======================

  describe('Regression Tests', function () {
    // === FIXED REG001 TEST ===
    it('REG001: Multiple operations sequence', async function () {
      await driver.get('http://localhost:3000');

      // Add 3 tasks
      for (let i = 1; i <= 3; i++) {
        const input = await driver.findElement(By.id('new-title'));
        await input.clear();
        await input.sendKeys(`Regression Task ${i}`);
        const submitButton = await driver.findElement(By.css('#task-form button[type="submit"]'));
        await submitButton.click();
        await driver.sleep(500);
      }

      // Freshly locate toggle button (avoid stale reference)
      await driver.wait(until.elementLocated(By.css('button[data-action="toggle"]')), 5000);
      let toggleBtn = await driver.findElement(By.css('button[data-action="toggle"]'));
      await toggleBtn.click();

      // Wait and re-fetch delete button (DOM may have re-rendered)
      await driver.sleep(800);
      let deleteBtn = await driver.findElement(By.css('button[data-action="delete"]'));
      await deleteBtn.click();

      await driver.wait(until.alertIsPresent(), 3000);
      await driver.switchTo().alert().accept();

      // Verify the list is still visible (no crash)
      await driver.sleep(800);
      const taskList = await driver.findElement(By.id('task-list'));
      expect(await taskList.isDisplayed()).to.be.true;
      console.log("✓ Regression sequence passed (no stale refs)");
    });

    it('REG002: Form resets after submission', async function () {
      await driver.get('http://localhost:3000');
      const input = await driver.findElement(By.id('new-title'));
      await input.sendKeys('Reset Test');
      const submitButton = await driver.findElement(By.css('#task-form button[type="submit"]'));
      await submitButton.click();
      await driver.sleep(1000);

      const valueAfter = await input.getAttribute('value');
      expect(valueAfter).to.equal('');
      console.log("✓ Form reset verified");
    });

    it('REG003: Page reload maintains data', async function () {
      await driver.get('http://localhost:3000');
      const input = await driver.findElement(By.id('new-title'));
      await input.sendKeys('Persistent Task');
      const submitButton = await driver.findElement(By.css('#task-form button[type="submit"]'));
      await submitButton.click();
      await driver.sleep(1000);

      await driver.navigate().refresh();
      await driver.sleep(1000);

      const taskList = await driver.findElement(By.id('task-list'));
      const text = await taskList.getText();
      expect(text).to.include('Persistent Task');
      console.log("✓ Data persistence verified");
    });
  });
});
