package pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utility.TestUtil;
import java.util.List;
import java.util.stream.IntStream;
import org.testng.Assert;

public class ProductPage extends TestUtil {

    WebDriver driver ;

    public ProductPage (WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css="div.card button:nth-of-type(2)")
    List<WebElement> addToCart;

    @FindBy(css="div.card div h5")
    List<WebElement> productName;

    @FindBy(xpath="//button[@routerlink='/dashboard/cart']")
    WebElement cartButton;

    @FindBy(xpath="//p[@class='itemNumber']/parent::div//following-sibling::h3")
    List<WebElement> getProductNameFromCart;

    @FindBy(xpath = "//button[text()='Checkout']")
    WebElement checkout;


    By cart =By.xpath("//button[@routerlink='/dashboard/cart']");
    By toastMessage = By.cssSelector("#toast-container");
    By spinner = By.cssSelector(".ng-animating");
    By overLay =By.cssSelector(".ngx-spinner-overlay");
    By checkoutBtn = By.xpath("//button[text()='Checkout']");



    public void addProductsToCart(String getProductName) throws InterruptedException {
        System.out.println("Searching for: " + getProductName);

        waifForVisibilityOfAllElements(productName);

        // Print all UI product names
        productName.forEach(e -> System.out.println("UI product: " + e.getText()));

        IntStream.range(0, productName.size())
                .filter(i -> productName.get(i).getText().toUpperCase().contains(getProductName.toUpperCase()))
                .findFirst()
                .ifPresent(i -> {
                    System.out.println("Matched index: " + i);
                    addToCart.get(i).click();
                });

    }

    public void viewAddedItemsInCart(){
        waitForInvisibilityOfElementLocated(toastMessage);
        waitForInvisibilityOfElementLocated(spinner);
        waitForVisibilityOfElementLocated(cart);
        cartButton.click();
    }

    public boolean verifyAddedProductsInCart(String getProduct){
     Boolean verifyCartName = getProductNameFromCart.stream()
             .anyMatch(s->s.getText().contains(getProduct));

        waitForInvisibilityOfElementLocated(toastMessage);
        waitForInvisibilityOfElementLocated(spinner);
        waitForInvisibilityOfElementLocated(overLay);

        return verifyCartName;
    }

    public PaymentPage proceedToCheckout(String url){
     waitForVisibilityOfElementLocated(checkoutBtn);
     javaScripExecutor(checkout);
     checkout.click();
     waitForUrlContains(url);
     PaymentPage paymentPage = new PaymentPage(driver);
     return  paymentPage;
    }

}
