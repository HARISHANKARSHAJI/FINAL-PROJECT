package project;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Projectnew {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\SELENIUM DRIVERS\\chromedriver-win32\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://demo.guru99.com/telecom/index.html");
    }

    @BeforeMethod
    public void goHome() {
        // Make sure we're always at the home page before starting a test
        driver.get("https://demo.guru99.com/telecom/index.html");
    }

    @Test(priority = 0)
    public void validateHomePageTitle() {
        String expectedTitle = "Guru99 Telecom";
        String actualTitle = driver.getTitle();
        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Actual Title is same as expected");
        } else {
            System.out.println("Actual Title is not same as expected");
        }
    }

    @Test(priority = 1)
    public void addCustomer() throws IOException, InterruptedException  {
    	driver.findElement(By.linkText("Add Customer")).click();

        driver.findElement(By.xpath("//*[@id=\"main\"]/div/form/div/div[1]/label")).click();
        driver.findElement(By.id("fname")).sendKeys("harishankar");
        driver.findElement(By.id("lname")).sendKeys("shaji c");
        driver.findElement(By.id("email")).sendKeys("harishankar@example.com");
        driver.findElement(By.name("addr")).sendKeys("yordhanapuram");
        driver.findElement(By.id("telephoneno")).sendKeys("9876543210");
        driver.findElement(By.name("submit")).click();
        Thread.sleep(4000);

        // Take screenshot
        File file = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file, new File("C:\\FINAL_PROJECT_MANUAL&automation\\images.png"));
        System.out.println("Screenshot saved successfully");
    }

    @Test(priority = 2)
    public void addTariffPlan() throws InterruptedException {
        driver.findElement(By.linkText("Add Tariff Plan")).click();
        driver.findElement(By.id("rental1")).sendKeys("200");
        driver.findElement(By.id("local_minutes")).sendKeys("1100");
        driver.findElement(By.id("inter_minutes")).sendKeys("550");
        driver.findElement(By.id("sms_pack")).sendKeys("200");
        driver.findElement(By.id("minutes_charges")).sendKeys("10");
        driver.findElement(By.id("inter_charges")).sendKeys("20");
        driver.findElement(By.id("sms_charges")).sendKeys("10");
        driver.findElement(By.name("submit")).click();
        Thread.sleep(4000);
    }

    @Test(priority = 3)
    public void addTariffPlanToCustomer() throws InterruptedException{
        driver.findElement(By.linkText("Add Tariff Plan to Customer")).click();
        driver.findElement(By.id("customer_id")).sendKeys("273964");
        driver.findElement(By.name("submit")).click();
        driver.findElement(By.name("submit")).click();
        Thread.sleep(4000);
    }

    @Test(priority = 4)
    public void payBillingWithCustomerID()  throws InterruptedException {
        driver.findElement(By.linkText("Pay Billing")).click();
        driver.findElement(By.id("customer_id")).sendKeys("273964");
        driver.findElement(By.name("submit")).click();
        Thread.sleep(4000);
    }

    @AfterClass
    public void close() {
        driver.quit();
    }
}

