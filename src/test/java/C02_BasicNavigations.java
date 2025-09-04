package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C02_BasicNavigations {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Go to www.facebook.com
        driver.get("https://www.facebook.com");
        Thread.sleep(1000);

        // Maximize Window
        driver.manage().window().maximize();
        Thread.sleep(1000);

        // Go to www.amazon.com
        driver.navigate().to("https://www.amazon.com");
        Thread.sleep(1000);

        // Navigate Back
        driver.navigate().back();
        Thread.sleep(1000);

        // Navigate Forward
        driver.navigate().forward();
        Thread.sleep(1000);

        // Refresh The Page
        driver.navigate().refresh();
        Thread.sleep(1000);

        // Close the Browser
        driver.close();
    }
}