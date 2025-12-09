package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utility.TestUtil;

import java.util.List;

public class OrderDeatilsPage extends TestUtil {
    WebDriver driver;

    public OrderDeatilsPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css="button[routerlink='/dashboard/myorders']")
    WebElement orders;

    @FindBy(xpath = "//tr//td[2]")
    List<WebElement> getProducts;


    public void navigateToOrders(){
        waitForVisibilityOfElement(orders);
        orders.click();
    }

    public boolean verifyProductName(String product){
        Boolean value = getProducts.stream()
                .anyMatch(s->s.getText().contains(product));
        return value;
    }
}
