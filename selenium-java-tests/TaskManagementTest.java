// import org.openqa.selenium.By;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.WebElement;
// import org.openqa.selenium.chrome.ChromeDriver;
// import org.openqa.selenium.support.ui.Select;
// import java.time.Duration;
// import java.util.List;

// public class TaskManagementTest {

//     private WebDriver driver;

//     // Setup and launch the browser before each test
//     public void setup() {
//         // ChromeDriver path - absolute path to your project
//         System.setProperty("webdriver.chrome.driver", 
//             "C:\\BE books\\Sem1\\STQA output\\web-testing-project\\drivers\\chromedriver.exe");
//         driver = new ChromeDriver();
//         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//         driver.manage().window().maximize();
//         driver.get("http://localhost:3000/");
//     }

//     // Test: Creating a new task
//     public void testAddTask(String title, String priority) {
//         driver.findElement(By.id("new-title")).sendKeys(title);
        
//         // Use Select class for dropdown - priority values are "high", "medium", "low"
//         Select priorityDropdown = new Select(driver.findElement(By.id("new-priority")));
//         priorityDropdown.selectByValue(priority.toLowerCase());
        
//         driver.findElement(By.cssSelector("#task-form button[type='submit']")).click();
        
//         // Wait for UI refresh
//         try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
        
//         List<WebElement> elements = driver.findElements(By.cssSelector(".task-item .task-info"));
//         boolean taskFound = elements.stream().anyMatch(el -> el.getText().contains(title));
        
//         if (!taskFound) {
//             throw new AssertionError("New task not found: " + title);
//         }
//         System.out.println("✓ Task added successfully: " + title);
//     }

//     // Test: Marking a task as complete
//     public void testToggleCompletion(String title) {
//         List<WebElement> tasks = driver.findElements(By.cssSelector(".task-item"));
        
//         for (WebElement task : tasks) {
//             WebElement info = task.findElement(By.cssSelector(".task-info"));
//             if (info.getText().contains(title)) {
//                 // Find the Complete/Undo button
//                 WebElement toggleBtn = task.findElement(By.cssSelector("button[data-action='toggle']"));
//                 String buttonText = toggleBtn.getText();
//                 toggleBtn.click();
                
//                 try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
                
//                 System.out.println("✓ Task toggled: " + title + " (" + buttonText + ")");
//                 return;
//             }
//         }
//         throw new AssertionError("Task to toggle not found: " + title);
//     }

//     // Test: Deleting a task
//     public void testDeleteTask(String title) {
//         List<WebElement> tasks = driver.findElements(By.cssSelector(".task-item"));
        
//         for (WebElement task : tasks) {
//             WebElement info = task.findElement(By.cssSelector(".task-info"));
//             if (info.getText().contains(title)) {
//                 task.findElement(By.cssSelector("button[data-action='delete']")).click();
                
//                 // Handle the browser alert confirmation
//                 try { Thread.sleep(500); } catch (InterruptedException ignored) {}
//                 driver.switchTo().alert().accept();
                
//                 try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
                
//                 System.out.println("✓ Task deleted successfully: " + title);
//                 return;
//             }
//         }
//         throw new AssertionError("Task to delete not found: " + title);
//     }

//     // Additional Test: Verify task status change
//     public void testVerifyTaskCompletion(String title, boolean shouldBeCompleted) {
//         List<WebElement> tasks = driver.findElements(By.cssSelector(".task-item"));
        
//         for (WebElement task : tasks) {
//             WebElement info = task.findElement(By.cssSelector(".task-info"));
//             if (info.getText().contains(title)) {
//                 boolean isCompleted = info.getAttribute("class").contains("completed");
                
//                 if (isCompleted == shouldBeCompleted) {
//                     System.out.println("✓ Task status verified: " + title + 
//                         (shouldBeCompleted ? " is completed" : " is pending"));
//                 } else {
//                     throw new AssertionError("Task status mismatch for: " + title);
//                 }
//                 return;
//             }
//         }
//         throw new AssertionError("Task not found for verification: " + title);
//     }

//     // Cleanup after tests
//     public void tearDown() {
//         if (driver != null) {
//             try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
//             driver.quit();
//             System.out.println("\n✓ Browser closed");
//         }
//     }

//     public static void main(String[] args) {
//         TaskManagementTest test = new TaskManagementTest();
        
//         System.out.println("=== Starting Selenium Tests ===\n");
        
//         test.setup();

//         String taskTitle = "Selenium Test " + System.currentTimeMillis();
//         String priority = "high"; // Use "high", "medium", or "low"
        
//         try {
//             // Test 1: Add a new task
//             System.out.println("Test 1: Adding new task...");
//             test.testAddTask(taskTitle, priority);
            
//             // Test 2: Toggle task completion
//             System.out.println("\nTest 2: Marking task as complete...");
//             test.testToggleCompletion(taskTitle);
//             test.testVerifyTaskCompletion(taskTitle, true);
            
//             // Test 3: Toggle back to pending
//             System.out.println("\nTest 3: Marking task as pending again...");
//             test.testToggleCompletion(taskTitle);
//             test.testVerifyTaskCompletion(taskTitle, false);
            
//             // Test 4: Delete the task
//             System.out.println("\nTest 4: Deleting task...");
//             test.testDeleteTask(taskTitle);
            
//             System.out.println("\n=== All Selenium tests completed successfully! ===");
            
//         } catch (AssertionError e) {
//             System.err.println("\n✗ Test Failed: " + e.getMessage());
//             e.printStackTrace();
//         } catch (Exception e) {
//             System.err.println("\n✗ Unexpected Error: " + e.getMessage());
//             e.printStackTrace();
//         } finally {
//             test.tearDown();
//         }
//     }
// }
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

    private WebDriver driver;
    private WebDriverWait wait;

    public void setup() {
        System.setProperty("webdriver.chrome.driver", 
            "C:\\BE books\\Sem1\\STQA output\\web-testing-project\\drivers\\chromedriver.exe");
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("http://localhost:3000/");
    }

    // Verify page title is "Task Management"
    public void testPageTitle() {
        wait.until(ExpectedConditions.titleIs("Task Management"));
        String actualTitle = driver.getTitle();
        if (!actualTitle.equals("Task Management")) {
            throw new AssertionError("Expected title 'Task Management' but got '" + actualTitle + "'");
        }
        System.out.println("✓ Page title verified: " + actualTitle);
    }

    // Test: Creating a new task
    public void testAddTask(String title, String priority) {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("new-title"))).sendKeys(title);

        Select priorityDropdown = new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("new-priority"))));
        priorityDropdown.selectByValue(priority.toLowerCase());

        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#task-form button[type='submit']"))).click();

        // Wait for tasks to refresh
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".task-item")));

        List<WebElement> elements = driver.findElements(By.cssSelector(".task-item .task-info"));
        boolean taskFound = elements.stream().anyMatch(el -> el.getText().contains(title));

        if (!taskFound) {
            throw new AssertionError("New task not found: " + title);
        }
        System.out.println("✓ Task added successfully: " + title);
    }

    public void testToggleCompletion(String title) {
        List<WebElement> tasks = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".task-item")));

        for (WebElement task : tasks) {
            WebElement info = task.findElement(By.cssSelector(".task-info"));
            if (info.getText().contains(title)) {
                WebElement toggleBtn = task.findElement(By.cssSelector("button[data-action='toggle']"));
                toggleBtn.click();
                System.out.println("✓ Task toggled: " + title);
                return;
            }
        }
        throw new AssertionError("Task to toggle not found: " + title);
    }

    public void testDeleteTask(String title) {
        List<WebElement> tasks = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".task-item")));

        for (WebElement task : tasks) {
            WebElement info = task.findElement(By.cssSelector(".task-info"));
            if (info.getText().contains(title)) {
                WebElement deleteBtn = task.findElement(By.cssSelector("button[data-action='delete']"));
                deleteBtn.click();

                // Handle browser alert confirmation
                wait.until(ExpectedConditions.alertIsPresent());
                driver.switchTo().alert().accept();

                System.out.println("✓ Task deleted successfully: " + title);
                return;
            }
        }
        throw new AssertionError("Task to delete not found: " + title);
    }

    public void testVerifyTaskCompletion(String title, boolean shouldBeCompleted) {
        List<WebElement> tasks = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".task-item")));

        for (WebElement task : tasks) {
            WebElement info = task.findElement(By.cssSelector(".task-info"));
            if (info.getText().contains(title)) {
                boolean isCompleted = info.getAttribute("class").contains("completed");

                if (isCompleted == shouldBeCompleted) {
                    System.out.println("✓ Task status verified: " + title +
                        (shouldBeCompleted ? " is completed" : " is pending"));
                } else {
                    throw new AssertionError("Task status mismatch for: " + title);
                }
                return;
            }
        }
        throw new AssertionError("Task not found for verification: " + title);
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("\n✓ Browser closed");
        }
    }

    public static void main(String[] args) {
        TaskManagementTest test = new TaskManagementTest();
        System.out.println("=== Starting Selenium Tests ===\n");
        test.setup();

        try {
            test.testPageTitle();

            String taskTitle = "Selenium Test " + System.currentTimeMillis();
            String priority = "high";

            System.out.println("Test 1: Adding new task...");
            test.testAddTask(taskTitle, priority);

            System.out.println("\nTest 2: Marking task as complete...");
            test.testToggleCompletion(taskTitle);
            test.testVerifyTaskCompletion(taskTitle, true);

            System.out.println("\nTest 3: Marking task as pending again...");
            test.testToggleCompletion(taskTitle);
            test.testVerifyTaskCompletion(taskTitle, false);

            System.out.println("\nTest 4: Deleting task...");
            test.testDeleteTask(taskTitle);

            System.out.println("\n=== All Selenium tests completed successfully! ===");

        } catch (AssertionError e) {
            System.err.println("\n✗ Test Failed: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("\n✗ Unexpected Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
