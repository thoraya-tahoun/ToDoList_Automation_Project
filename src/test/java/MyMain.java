import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class MyMain {

    public static void main(String[] args) throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName("emulator-5554");
        options.setApp("C:\\apk\\app-mock-debug.apk");
        options.setAutomationName("UiAutomator2");
        options.setPlatformName("Android");
        options.setPlatformVersion("13");

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        By addButton = AppiumBy.id("com.example.android.architecture.blueprints.master.mock:id/add_task_fab");
        By taskTitle = AppiumBy.id("com.example.android.architecture.blueprints.master.mock:id/add_task_title_edit_text");
        By taskDescription = AppiumBy.id("com.example.android.architecture.blueprints.master.mock:id/add_task_description_edit_text");
        By saveButton = AppiumBy.id("com.example.android.architecture.blueprints.master.mock:id/save_task_fab");
        By taskItem = AppiumBy.xpath("//android.widget.TextView[@resource-id=\"com.example.android.architecture.blueprints.master.mock:id/title_text\"]");

        try {
//            ======================================================scenario 1 add task
            wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(taskTitle)).sendKeys("Test Task Title");
            wait.until(ExpectedConditions.visibilityOfElementLocated(taskDescription)).sendKeys("Test Task Description");
            wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(taskItem));

//            ======================================================scenario 2 edit task
            wait.until(ExpectedConditions.elementToBeClickable(taskItem)).click();

            By editButton = AppiumBy.id("com.example.android.architecture.blueprints.master.mock:id/edit_task_fab");
            wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();

            By titleField = AppiumBy.id("com.example.android.architecture.blueprints.master.mock:id/add_task_title_edit_text");
            wait.until(ExpectedConditions.visibilityOfElementLocated(titleField)).clear();
            wait.until(ExpectedConditions.visibilityOfElementLocated(titleField)).sendKeys("Updated Task Title");

            By saveEditButton = AppiumBy.id("com.example.android.architecture.blueprints.master.mock:id/save_task_fab");
            wait.until(ExpectedConditions.elementToBeClickable(saveEditButton)).click();

            By updatedTask = AppiumBy.xpath("//android.widget.TextView[@text='Updated Task Title']");
            wait.until(ExpectedConditions.visibilityOfElementLocated(updatedTask));

//            ======================================================scenario 3 check task as done
            By checkBox = AppiumBy.id("com.example.android.architecture.blueprints.master.mock:id/complete_checkbox");
            wait.until(ExpectedConditions.elementToBeClickable(checkBox)).click();

            boolean isChecked = Boolean.parseBoolean(driver.findElement(checkBox).getAttribute("checked"));
            assert isChecked : "Task is not marked completed";

//            ======================================================scenario 4 add task 2 as active
            wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(taskTitle)).sendKeys("Task 2");
            wait.until(ExpectedConditions.visibilityOfElementLocated(taskDescription)).sendKeys("Desc 2");
            wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();

            By task2 = AppiumBy.xpath("//android.widget.TextView[@text='Task 2']");
            wait.until(ExpectedConditions.visibilityOfElementLocated(task2));

//            ======================================================scenario 5 filter completed tasks
            By filterButton = AppiumBy.accessibilityId("Filter");
            wait.until(ExpectedConditions.elementToBeClickable(filterButton)).click();

            By completedFilter = AppiumBy.xpath("//android.widget.TextView[@text='Completed']");
            wait.until(ExpectedConditions.elementToBeClickable(completedFilter)).click();

            By completedTask = AppiumBy.xpath("//android.widget.TextView[@text='Updated Task Title']");
            wait.until(ExpectedConditions.visibilityOfElementLocated(completedTask));

            boolean isTask2Hidden = wait.until(ExpectedConditions.invisibilityOfElementLocated(task2));
            assert isTask2Hidden : "Active task is visible in Completed filter";

//            ======================================================scenario 6 delete task
            wait.until(ExpectedConditions.elementToBeClickable(completedTask)).click();

            By deleteButton = AppiumBy.accessibilityId("Delete task");
            wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();

            boolean isRemoved = wait.until(ExpectedConditions.invisibilityOfElementLocated(completedTask));
            assert isRemoved : "Task still exists after deletion";
        } finally {
            driver.quit();
        }
    }
}
