package E2E;

import base.TestBase;
import listeners.RetryTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.ProductPage;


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

//    @Test(retryAnalyzer = RetryTest.class)
    public void verifyInvalidLoginTest() throws IOException {
        loginPage.loginToApplication(mail,password);
        String verifyError=loginPage.getInvalidErrorMessage();
        Assert.assertEquals(verifyError,"Incorrect email or password.");
    }

//    @Test
    public void verifyInvalidProductsError() throws IOException, InterruptedException {
        ProductPage productPage =loginPage.loginToApplication(mail,validPassword);
        System.out.println("Completed!!");
        productPage.addProductsToCart(rigtproduct);
        System.out.println("Product added successfully");
        productPage.viewAddedItemsInCart();
        Boolean value =productPage.verifyAddedProductsInCart(product);
        Assert.assertFalse(value);
    }
}
