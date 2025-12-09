package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utility.TestUtil;

public class LoginPage extends TestUtil {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }



    @FindBy(css = "input[id='userEmail']")
    WebElement getUsername;

    @FindBy(css="input[id='userPassword']")
    WebElement getPassword;

    @FindBy(css="input[id='login']")
    WebElement login;

    @FindBy(css="div[class*='toast-error']")
    WebElement error;


    public ProductPage loginToApplication(String user , String password){
        getUsername.sendKeys(user);
        getPassword.sendKeys(password);
        login.click();
        ProductPage productPage= new ProductPage(driver);
        return productPage;
    }

    public void openUrl(){
        driver.get("https://rahulshettyacademy.com/client");
    }

    public String getInvalidErrorMessage(){
        waitForVisibilityOfElement(error);
       String message= error.getText();

        return message;
    }


}
