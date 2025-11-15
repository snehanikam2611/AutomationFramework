package ecommerce.Tests;

import ecommerce.pageOjects.LandingPage;
import ecommerce.pageOjects.utilities.AbstractComponents;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    public WebDriver driver;
    public LandingPage landingPage;

    public WebDriver initializeDriver() throws IOException {

        Properties prop = new Properties();

        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
                + "\\src\\main\\java\\ecommerce\\resources//GlobalData.properties");
        prop.load(fis);

        String browserName =  System.getProperty("browser")!=null ? System.getProperty("browser") :prop.getProperty("browserName");


        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();

//        System.setProperty("webdriver.chrome.driver","D:\\Automation\\Drivers\\chromedriver.exe");

            driver = new ChromeDriver();

        } else if (browserName.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        return driver;

    }


    @BeforeMethod(alwaysRun = true)
    public LandingPage launchApplication() throws IOException {

        driver = initializeDriver();
        landingPage = new LandingPage(driver);
        landingPage.goTo();
        return landingPage;


    }

    @AfterMethod(alwaysRun = true)

    public void tearDown() {
        driver.close();
    }

    public String getScreenShot(String testcaseName, WebDriver driver) throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File destination= new File(System.getProperty("user.dir")+"\\Reports\\Screenshots"+testcaseName+".png");
        FileUtils.copyFile(source,destination);
        return destination.getAbsolutePath();

    }


}
