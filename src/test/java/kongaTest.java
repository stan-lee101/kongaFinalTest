import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class kongaTest {

    private WebDriver driver;

    @BeforeTest
    public void startUp() {
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test()
    public void kongaPurchaseTest() throws InterruptedException {
        openKonga();
        signInToKonga();
        findComputer();
        checkout();
    }

    @Step("Open Konga Website")
    public void openKonga() throws InterruptedException {
        // Visit the URL
        driver.get("https://www.konga.com");
        Thread.sleep(3000);
    }

    @Step("Signin to Konga Successfully")
    public void signInToKonga() throws InterruptedException {
        //Find and click on the login button
        driver.findElement(By.xpath("//*[@id=\"nav-bar-fix\"]/div[1]/div/div[4]/a")).click();
        Thread.sleep(5000);

        // Enter username on the modal
        driver.findElement(By.id("username")).sendKeys("username");

        // Enter pasword
        driver.findElement(By.id("password")).sendKeys("Carbon1680");

        // Click on the Login Button
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[4]/section/section/div/aside/div[2]/div/form/div[3]/button")).click();
        Thread.sleep(5000);
    }

    @Step("Find the shop item - Macbook")
    public void findComputer() throws InterruptedException {
        //Click on Computers and Accessories on Categories
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/nav/div[3]/div[2]/div/a[2]")).click();
        Thread.sleep(3000);

        //Click on Computer and Accessories on Side Bar
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/main/section/section/section/section/div/section/div[2]/div[2]/ul/li[6]/a")).click();
        Thread.sleep(3000);

        //Click on Laptop Subcategory
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/main/section/section/section/section/div/section/div[2]/div[2]/ul/li[3]/a")).click();
        Thread.sleep(3000);

        //Click on Apple MacBooks
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/main/section/section/section/section/div/section/div[2]/div[2]/ul/li/a/ul/li[1]/a")).click();
        Thread.sleep(3000);

        //Add an Item to cart
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/main/section/section/section/section/section/section/ul/li[1]/article/div[2]/form/div[2]/button")).click();
        Thread.sleep(5000);
    }

    @Step("Checkout with invalid card details")
    public void checkout() throws InterruptedException {
        //Open Cart
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/nav/div[3]/div[1]/div/a[3]")).click();
        Thread.sleep(3000);

        //Click on checkout
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/section/div/aside/div[3]/div/div[2]/button")).click();
        Thread.sleep(5000);

        //Click add delivery address
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/section/main/div/div[3]/div[1]/section[1]/div/div/div[2]/div[1]/div[2]/div[1]/div/button")).click();
        Thread.sleep(4000);

        //Select delivery address
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/section/section/div/aside/div[2]/div/div/div[2]/div/form/button")).click();
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/section/section/div/aside/div[3]/div/div/div/a")).click();
        Thread.sleep(3000);

        //Select pay now in payment options
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/section/main/div/div[3]/div[1]/section[2]/div/div[2]/div[1]/div[1]/span")).click();
        Thread.sleep(2000);

        //Click on Continue to Payment
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/section/main/div/div[3]/div[1]/section[2]/div/div[2]/div[3]/div[2]/div/button")).click();
        Thread.sleep(10000);

        //switching to iframe
        driver.switchTo().frame("kpg-frame-component");
        Thread.sleep(10000);

        //Click on Card option
        driver.findElement(By.xpath("/html/body/section/section/section/div[2]/div[3]/div[1]/div[2]/div/div[3]/button")).click();
        Thread.sleep(3000);

        //Enter Invalid Card details
        driver.findElement(By.id("card-number")).sendKeys("123456789999");
        driver.findElement(By.id("expiry")).sendKeys("123");
        driver.findElement(By.id("cvv")).sendKeys("00");
        Thread.sleep(2000);

        //Click Pay Now Button
        driver.findElement(By.id("validateCardForm")).click();
        Thread.sleep(2000);

        Allure.step("Capture error message for report");
        //Capture invalid card number error
        String cardError = driver.findElement(By.id("card-number_unhappy")).getText();
        Allure.step("Card error captured: " + cardError);

        //Capture expired error
        String expiryError = driver.findElement(By.id("expiry_unhappy")).getText();
        Allure.step("Expiry error captured: " + expiryError);

        //Capture wrong CVV
        String cvvError = driver.findElement(By.id("cvv_unhappy")).getText();
        Allure.step("CVV error captured: " + cvvError);

        Allure.addAttachment("card-number_unhappy", cardError);
        Allure.addAttachment("expiry_unhappy", expiryError);
        Allure.addAttachment("cvv_unhappy", cvvError);

        //Print error
        System.out.println("Invalid card details");

        //Close the iframe that displays the input card modal
        driver.findElement(By.xpath("//html/body/section/section/section/div[2]/div[1]/aside")).click();
        Thread.sleep(5000);
    }

    //Close browser
    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
