package sit707_week2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/**
 * This class demonstrates Selenium locator APIs to identify HTML elements.
 */
public class SeleniumOperations {

    public static void sleep(int sec) {
        try {
            Thread.sleep(sec * 1000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void officeworks_registration_page(String url) {
        WebDriverManager.chromedriver().setup();

        System.out.println("Opening Chrome for Officeworks...");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get(url);
            sleep(4);

            // First name
            WebElement firstName = driver.findElement(By.id("firstname"));
            firstName.sendKeys("KESHAV");

            // Last name
            WebElement lastName = driver.findElement(By.id("lastname"));
            lastName.sendKeys("Bansal");

            // Email
            WebElement email = driver.findElement(By.id("email"));
            email.sendKeys("keshavbansal@gmail.com");

            // Weak password on purpose so the form does not submit successfully
            WebElement password = driver.findElement(By.id("password"));
            password.sendKeys("123");

            sleep(2);

            // Create account button
            WebElement createAccountButton = driver.findElement(
                    By.xpath("//button[contains(.,'Create account')]"));
            createAccountButton.click();

            sleep(4);

            // Screenshot after validation error appears
            takeScreenshot(driver, "officeworks_registration.png");

        } catch (Exception e) {
            System.out.println("Officeworks page locators may have changed.");
            e.printStackTrace();
            takeScreenshot(driver, "officeworks_registration_error.png");
        } finally {
            sleep(2);
            driver.quit();
        }
    }

    public static void demo_registration_page(String url) {
        WebDriverManager.chromedriver().setup();

        System.out.println("Opening Chrome for Demo Registration site...");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get(url);
            sleep(4);

            // First Name
            driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Keshav");

            // Last Name
            driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Bansal");

            // Address
            driver.findElement(By.xpath("//textarea")).sendKeys("Melbourne, Australia");

            // Email
            driver.findElement(By.xpath("//input[@type='email']")).sendKeys("Keshavbansal@test.com");

            // Phone
            driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("0412345678");

            // Gender
            driver.findElement(By.xpath("//input[@value='Male']")).click();

            // Hobbies
            driver.findElement(By.id("checkbox1")).click();

            // Language dropdown open and select one language
            driver.findElement(By.id("msdd")).click();
            sleep(1);
            driver.findElement(By.xpath("//a[text()='English']")).click();

            // Skills dropdown
            Select skills = new Select(driver.findElement(By.id("Skills")));
            skills.selectByVisibleText("Java");

            // Country dropdown
            Select country = new Select(driver.findElement(By.id("countries")));
            country.selectByVisibleText("Australia");

            // Date of birth
            Select year = new Select(driver.findElement(By.id("yearbox")));
            year.selectByVisibleText("2003");

            Select month = new Select(driver.findElement(By.xpath("//select[@placeholder='Month']")));
            month.selectByVisibleText("May");

            Select day = new Select(driver.findElement(By.id("daybox")));
            day.selectByVisibleText("15");

            // Password
            driver.findElement(By.id("firstpassword")).sendKeys("abc123");

            // Confirm Password
            driver.findElement(By.id("secondpassword")).sendKeys("abc123");

            sleep(2);

            // Screenshot
            takeScreenshot(driver, "demo_registration.png");

        } catch (Exception e) {
            System.out.println("Demo site locators may have changed.");
            e.printStackTrace();
            takeScreenshot(driver, "demo_registration_error.png");
        } finally {
            sleep(2);
            driver.quit();
        }
    }

    public static void takeScreenshot(WebDriver driver, String fileName) {
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(fileName);
            Files.copy(srcFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Screenshot saved: " + destFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}