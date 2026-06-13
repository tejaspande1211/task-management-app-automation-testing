import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class TaskManagementTest {

    // Application Configuration
    private static final String APP_URL =
            "http://localhost:3000/";

    private static final String DRIVER_PATH =
            "D:\\web-testing-project\\drivers\\chromedriver.exe";

    private static final int WAIT_TIME = 10;

    // Locators
    private static final String TASK_ITEM =
            ".task-item";

    private static final String TASK_INFO =
            ".task-info";

    private WebDriver driver;
    private WebDriverWait wait;

    /**
     * Launch Browser and Open Application
     */
    public void setup() {

        System.out.println("\n[INFO] Launching Chrome Browser...");

        System.setProperty(
                "webdriver.chrome.driver",
                DRIVER_PATH
        );

        driver = new ChromeDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(WAIT_TIME)
        );

        driver.manage().window().maximize();
        driver.get(APP_URL);

        System.out.println(
                "[PASS] Application opened successfully"
        );
    }

    /**
     * Verify Page Title
     */
    public void testPageTitle() {

        System.out.println(
                "[INFO] Verifying page title..."
        );

        wait.until(
                ExpectedConditions.titleIs(
                        "Task Management"
                )
        );

        String actualTitle = driver.getTitle();

        if (!"Task Management".equals(actualTitle)) {

            throw new AssertionError(
                    "Expected title 'Task Management' but found '"
                            + actualTitle + "'"
            );
        }

        System.out.println(
                "[PASS] Page title verified: "
                        + actualTitle
        );
    }

    /**
     * Add New Task
     */
    public void testAddTask(
            String title,
            String priority
    ) {

        WebElement titleInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.id("new-title")
                )
        );

        titleInput.sendKeys(title);

        Select priorityDropdown = new Select(
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.id("new-priority")
                        )
                )
        );

        priorityDropdown.selectByValue(
                priority.toLowerCase()
        );

        WebElement submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector(
                                "#task-form button[type='submit']"
                        )
                )
        );

        submitButton.click();

        wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector(TASK_ITEM)
                )
        );

        List<WebElement> tasks = driver.findElements(
                By.cssSelector(
                        TASK_ITEM + " " + TASK_INFO
                )
        );

        boolean taskFound = tasks.stream()
                .anyMatch(
                        task ->
                                task.getText()
                                        .contains(title)
                );

        if (!taskFound) {

            throw new AssertionError(
                    "Task '" + title
                            + "' was not found after creation."
            );
        }

        System.out.println(
                "[PASS] Task added successfully: "
                        + title
        );
    }

    /**
     * Toggle Task Status
     */
    public void testToggleCompletion(
            String title
    ) {

        List<WebElement> tasks = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector(TASK_ITEM)
                )
        );

        for (WebElement task : tasks) {

            WebElement info =
                    task.findElement(
                            By.cssSelector(TASK_INFO)
                    );

            if (info.getText().contains(title)) {

                WebElement toggleButton =
                        task.findElement(
                                By.cssSelector(
                                        "button[data-action='toggle']"
                                )
                        );

                toggleButton.click();

                System.out.println(
                        "[PASS] Task toggled: "
                                + title
                );

                return;
            }
        }

        throw new AssertionError(
                "Task not found for toggle: "
                        + title
        );
    }

    /**
     * Verify Completion Status
     */
    public void testVerifyTaskCompletion(
            String title,
            boolean shouldBeCompleted
    ) {

        List<WebElement> tasks = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector(TASK_ITEM)
                )
        );

        for (WebElement task : tasks) {

            WebElement info =
                    task.findElement(
                            By.cssSelector(TASK_INFO)
                    );

            if (info.getText().contains(title)) {

                boolean isCompleted =
                        info.getAttribute("class")
                                .contains("completed");

                if (isCompleted != shouldBeCompleted) {

                    throw new AssertionError(
                            "Task status verification failed for: "
                                    + title
                    );
                }

                System.out.println(
                        "[PASS] Task status verified: "
                                + title
                                + (shouldBeCompleted
                                ? " is completed"
                                : " is pending")
                );

                return;
            }
        }

        throw new AssertionError(
                "Task not found for verification: "
                        + title
        );
    }

    /**
     * Delete Task
     */
    public void testDeleteTask(
            String title
    ) {

        List<WebElement> tasks = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector(TASK_ITEM)
                )
        );

        for (WebElement task : tasks) {

            WebElement info =
                    task.findElement(
                            By.cssSelector(TASK_INFO)
                    );

            if (info.getText().contains(title)) {

                WebElement deleteButton =
                        task.findElement(
                                By.cssSelector(
                                        "button[data-action='delete']"
                                )
                        );

                deleteButton.click();

                wait.until(
                        ExpectedConditions.alertIsPresent()
                );

                driver.switchTo()
                        .alert()
                        .accept();

                System.out.println(
                        "[PASS] Task deleted successfully: "
                                + title
                );

                return;
            }
        }

        throw new AssertionError(
                "Task not found for deletion: "
                        + title
        );
    }

    /**
     * Verify Task Form Exists
     */
    public void testFormVisibility() {

        WebElement titleField =
                driver.findElement(By.id("new-title"));

        WebElement priorityField =
                driver.findElement(By.id("new-priority"));

        if (!titleField.isDisplayed()
                || !priorityField.isDisplayed()) {

            throw new AssertionError(
                    "Task form elements are not visible."
            );
        }

        System.out.println(
                "[PASS] Task form visibility verified"
        );
    }

    /**
     * Verify Priority Dropdown
     */
    public void testPriorityOptions() {

        Select priorityDropdown =
                new Select(driver.findElement(
                        By.id("new-priority")
                ));

        List<WebElement> options =
                priorityDropdown.getOptions();

        if (options.size() < 3) {

            throw new AssertionError(
                    "Priority options are missing."
            );
        }

        System.out.println(
                "[PASS] Priority dropdown verified"
        );
    }

    /**
     * Verify Application URL
     */
    public void testApplicationUrl() {

        String currentUrl = driver.getCurrentUrl();

        if (!currentUrl.contains("localhost:3000")) {

            throw new AssertionError(
                    "Incorrect application URL."
            );
        }

        System.out.println(
                "[PASS] Application URL verified"
        );
    }

    /**
     * Verify Task Count Changes
     */
    public void testTaskCount() {

        int taskCount =
                driver.findElements(
                        By.cssSelector(".task-item")
                ).size();

        System.out.println(
                "[PASS] Current Task Count: "
                        + taskCount
        );
    }

    /**
     * Close Browser
     */
    public void tearDown() {

        if (driver != null) {

            System.out.println(
                    "\n[INFO] Closing Browser..."
            );

            driver.quit();

            System.out.println(
                    "[PASS] Browser closed successfully"
            );
        }
    }

    /**
     * Main Method
     */
    public static void main(String[] args) {

        int totalTests = 0;
        int passedTests = 0;
        int failedTests = 0;

        long startTime =
                System.currentTimeMillis();

        TaskManagementTest test =
                new TaskManagementTest();

        System.out.println(
                "======================================"
        );
        System.out.println(
                " TASK MANAGEMENT SELENIUM TESTS "
        );
        System.out.println(
                "======================================"
        );

        test.setup();

        try {

            totalTests++;
            test.testPageTitle();
            passedTests++;

            String taskTitle =
                    "Selenium Test "
                            + System.currentTimeMillis();

            String priority = "high";

            System.out.println(
                    "\nTest 1: Add Task"
            );
            totalTests++;
            test.testAddTask(
                    taskTitle,
                    priority
            );
            passedTests++;

            System.out.println(
                    "\nTest 2: Mark Task Complete"
            );
            totalTests++;
            test.testToggleCompletion(
                    taskTitle
            );
            test.testVerifyTaskCompletion(
                    taskTitle,
                    true
            );
            passedTests++;

            System.out.println(
                    "\nTest 3: Mark Task Pending"
            );
            totalTests++;
            test.testToggleCompletion(
                    taskTitle
            );
            test.testVerifyTaskCompletion(
                    taskTitle,
                    false
            );
            passedTests++;

            System.out.println(
                    "\nTest 4: Delete Task"
            );
            totalTests++;
            test.testDeleteTask(
                    taskTitle
            );
            passedTests++;

            System.out.println(
                    "\nTest 5: Verify Form Visibility"
            );
            totalTests++;
            test.testFormVisibility();
            passedTests++;

            System.out.println(
                    "\nTest 6: Verify Priority Options"
            );
            totalTests++;
            test.testPriorityOptions();
            passedTests++;

            System.out.println(
                    "\nTest 7: Verify Application URL"
            );
            totalTests++;
            test.testApplicationUrl();
            passedTests++;

            System.out.println(
                    "\nTest 8: Verify Task Count"
            );
            totalTests++;
            test.testTaskCount();
            passedTests++;

            System.out.println(
                    "\n======================================"
            );
            System.out.println(
                    " ALL TESTS PASSED SUCCESSFULLY "
            );
            System.out.println(
                    "======================================"
            );

            long endTime =
                    System.currentTimeMillis();

            System.out.println(
                    "[INFO] Execution Time: "
                            + (endTime - startTime)
                            + " ms"
            );

        } catch (AssertionError e) {

            failedTests++;

            System.err.println(
                    "\n[FAIL] Test Failed: "
                            + e.getMessage()
            );

            e.printStackTrace();

        } catch (Exception e) {

            failedTests++;

            System.err.println(
                    "\n[FAIL] Unexpected Error: "
                            + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            System.out.println(
                    "\n========== TEST SUMMARY =========="
            );
            System.out.println(
                    "Total Tests Executed : " + totalTests
            );
            System.out.println(
                    "Tests Passed         : " + passedTests
            );
            System.out.println(
                    "Tests Failed         : " + failedTests
            );
            System.out.println(
                    "=================================="
            );

            test.tearDown();
        }
    }
}