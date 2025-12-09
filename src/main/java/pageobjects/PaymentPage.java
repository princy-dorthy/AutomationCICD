package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utility.TestUtil;

import java.util.List;

public class PaymentPage extends TestUtil {

    WebDriver driver;

    public PaymentPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[text()='CVV Code ']/parent::div//child::input")
    WebElement cvv;

    @FindBy(xpath = "//*[text()='Name on Card ']/parent::div//child::input")
    WebElement cardName;

    @FindBy(css = "input[placeholder='Select Country']")
    WebElement selectCountry;

    @FindBy(css = "section[class*='ta-results'] button")
    List<WebElement> countryList;

    @FindBy(xpath = "//a[text()='Place Order ']")
    WebElement placeOrder;


    By order = By.xpath("//a[text()='Place Order ']");



    public void enterPaymentDetails(String getCvv, String name) {
        cvv.sendKeys(getCvv);
        cardName.sendKeys(name);
    }


    public void selectCountryFromList(String country) {
        selectCountry.sendKeys(country);
        waifForVisibilityOfAllElements(countryList);
        for (WebElement option : countryList) {
            if (option.getText().equalsIgnoreCase(country)) {
                option.click();
                break;
            }
        }

    }


    public  ConfirmationPage orderPlacement() {
        waitForVisibilityOfElementLocated(order);
        javaScripExecutor(placeOrder);
        placeOrder.click();
        return new ConfirmationPage(driver);

    }




}
