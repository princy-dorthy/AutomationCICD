package ecom;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StandAloneTest {

    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();

        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/client");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        String product ="IPHONE 13 PRO";

        //Log into application :

        WebElement username = driver.findElement(By.cssSelector("input[id='userEmail']"));
        WebElement password = driver.findElement(By.cssSelector("input[id='userPassword']"));
        WebElement login = driver.findElement(By.cssSelector("input[id='login']"));

        username.sendKeys("lionkingrich@gmail.com");
        password.sendKeys("Apple@123");
        login.click();

        List<WebElement> addToCart = driver.findElements(By.cssSelector("div.card button:nth-of-type(2)"));
        List<WebElement> productName = driver.findElements(By.cssSelector("div.card div h5"));


//        for(int i=0;i<productName.size();i++){
//            String getProductName = productName.get(i).getText();
//            if(getProductName.contains(product)){
//                addToCart.get(i).click();
//                break;
//            }
//        }

        IntStream.range(0, productName.size())
                .filter(i -> productName.get(i).getText().contains(product))
                .findFirst()
                .ifPresent(i -> addToCart.get(i).click());






        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
//        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));

        WebElement cart = driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']/parent::li"));
        wait.until(ExpectedConditions.elementToBeClickable(cart)).click();
        System.out.println("Product added!!!");

        List<WebElement> getProductNameFromCart = driver.findElements(By.xpath("//p[@class='itemNumber']/parent::div//following-sibling::h3"));

//        System.out.println("Cart Name" +getProductNameFromCart.getText());


        Boolean verifyCartName = getProductNameFromCart.stream().anyMatch(s->s.getText().equalsIgnoreCase(product));

        System.out.println("Assertion "+verifyCartName);

        Assert.assertTrue(verifyCartName);

// Wait for toast message to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("#toast-container")));

// Wait for loading spinner to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));

//        WebElement checkout = driver.findElement(By.xpath("//button[text()='Checkout']"));

//        wait.until(ExpectedConditions.elementToBeClickable(checkout)).click();
        WebElement checkout = driver.findElement(By.xpath("//button[text()='Checkout']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkout);
        checkout.click();

        wait.until(ExpectedConditions.urlContains("https://rahulshettyacademy.com/client/#/dashboard/order"));

        WebElement cvv = driver.findElement(By.xpath("//*[text()='CVV Code ']/parent::div//child::input"));

        cvv.sendKeys("123");


        WebElement nameOnCard = driver.findElement(By.xpath("//*[text()='Name on Card ']/parent::div//child::input"));

        nameOnCard.sendKeys("Lionking");



        WebElement selectCountry = driver.findElement(By.cssSelector("input[placeholder='Select Country']"));

        selectCountry.sendKeys("Ind");

        List<WebElement> countryList = driver.findElements(By.cssSelector("section[class*='ta-results'] button"));

        for(WebElement option : countryList){
            if(option.getText().equalsIgnoreCase("India")){
                option.click();
                break;
            }
        }

        System.out.println("Selected Country "+selectCountry.getText());

        WebElement placeOrder = driver.findElement(By.xpath("//a[text()='Place Order ']"));
//        wait.until(ExpectedConditions.elementToBeClickable(placeOrder)).click();
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", placeOrder);
        placeOrder.click();

        Thread.sleep(5000);

        WebElement getOrderConfirmation = driver.findElement(By.cssSelector("td h1"));

        System.out.println(getOrderConfirmation.getText());

        List<WebElement> getTitle = driver.findElements(By.cssSelector("td div.title"));

        Assert.assertEquals(getTitle.get(0).getText().toLowerCase(),product.toLowerCase());

        System.out.println("Order Placement completed!!!");

        driver.close();


    }



}
