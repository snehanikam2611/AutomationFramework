package ecommerce.pageOjects;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class StandAloneTest {

    public static void main(String[] args) throws InterruptedException {

        String productName = "ZARA COAT 3";

        WebDriverManager.chromedriver().setup();

//        System.setProperty("webdriver.chrome.driver","D:\\Automation\\Drivers\\chromedriver.exe");

                WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://rahulshettyacademy.com/client/");

        driver.manage().window().maximize();

        LandingPage landingPage = new LandingPage(driver);

        driver.findElement(By.id("userEmail")).sendKeys("smrtsneha@gmail.com");

        driver.findElement(By.id("userPassword")).sendKeys("Bnym2615");

        driver.findElement(By.name("login")).click();

        List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

        WebElement prod = products.stream().filter(product -> product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3"))
                .findFirst().orElse(null);

        prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[routerlink*='cart']")));

        Thread.sleep(3000);

//        driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
        driver.findElement(By.xpath("//*[@routerlink='/dashboard/cart']")).click();


        List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));

        Boolean match = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));

        System.out.println(match);
        driver.findElement(By.cssSelector(".subtotal.cf.ng-star-inserted button")).click();
        driver.findElement(By.cssSelector("[placeholder='Select Country']")).sendKeys("India");

//        List<WebElement> countires = driver.findElements(By.cssSelector(".fa.fa-search"));
//      countires.stream().anyMatch(country -> country.getText().equalsIgnoreCase("India").click());

        driver.findElement(By.xpath("(//*[@class='fa fa-search'])[2]")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[contains(text(),'Place Order')]")).click();
        Thread.sleep(2000);
        String productID =  driver.findElement(By.cssSelector("label.ng-star-inserted")).getText();
        System.out.println(productID);


        driver.quit();


    }


}
