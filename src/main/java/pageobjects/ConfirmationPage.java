package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utility.TestUtil;

public class ConfirmationPage extends TestUtil {
    WebDriver driver;

    public ConfirmationPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);

    }

    @FindBy(css = "td h1")
    WebElement getConfirmation;

    @FindBy(css = "td div.title")
    WebElement getProductTitle;


    By confirm = By.cssSelector("td h1");

    public String verifyOrderPlaced(){
        waitForVisibilityOfElementLocated(confirm);
        String Message = getConfirmation.getText();
        return Message;
    }

    public String verifyOrderDetailsPage(){
        return getProductTitle.getText();
    }
}
