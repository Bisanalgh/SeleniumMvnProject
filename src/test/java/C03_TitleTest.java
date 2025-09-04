package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C03_TitleTest {

    public static void main(String[] args) throws InterruptedException {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open URL of Website
        driver.get("https://thinking-tester-contact-list.herokuapp.com/");

        // Get Title of current Page
        String title = driver.getTitle();
        System.out.println("title = " + title);

        // Validate/Compare Page Title
        if (title.equals("Contact List App")) {
            System.out.println("Test Passed!");
        } else {
            System.err.println("Test Failed!");
        }

        // Wait for 3 seconds
        Thread.sleep(3000);

        // Close Browser
        driver.quit();
    }

}