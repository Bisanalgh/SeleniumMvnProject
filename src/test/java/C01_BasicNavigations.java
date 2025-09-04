package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C01_BasicNavigations {

    public static void main(String[] args) throws InterruptedException {

        // Invoke Chrome Browser
        WebDriver driver = new ChromeDriver();

        // Navigate to URL: https://www.w3schools.com/
        driver.get("https://www.w3schools.com/");
        Thread.sleep(1000);

        // Navigate to URL: https://stackoverflow.com/
        driver.get("https://stackoverflow.com/");
        Thread.sleep(1000);

        // Come back to the w3schools using the back command
        driver.navigate().back();
        Thread.sleep(1000);

        // Go forward to stackoverflow using forward command
        driver.navigate().forward();
        Thread.sleep(1000);

        // Refresh the Browser
        driver.navigate().refresh();
        Thread.sleep(1000);

        // Close the Browser
        driver.close();
    }

}