package E2E;
import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;



import java.io.IOException;

public class ErrorValidations extends TestBase {

    String mail ="apple2026@gmail.com";
    String validPassword="Apple@2026";
    String password ="apple";
    String rigtproduct ="IPHONE 13 PRO";
    String url ="https://rahulshettyacademy.com/client";
    String product="berry";

    @Test
    public void checkTest(){
        driver.get("https://www.amazon.in");
        System.out.println(driver.getTitle());
    }

    @Test
    public void verifyInvalidLoginTest() throws IOException {
        loginPage.loginToApplication(mail,password);
        String verifyError=loginPage.getInvalidErrorMessage();
        Assert.assertEquals(verifyError,"Incorrect email or password.");
    }

    @Test
    public void verifyValidLoginTest() throws IOException {
        loginPage.loginToApplication(mail,validPassword);
    }
}
