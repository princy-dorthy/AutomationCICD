package E2E;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageobjects.ProductPage;

import java.io.IOException;

public class DataProviderTest extends TestBase {

    @Test (dataProvider = "getData")
    public void verifyDataFromDataProvider(String user,String password,String product) throws InterruptedException, IOException {
        ProductPage productPage = loginPage.loginToApplication(user, password);
        System.out.println("Completed!!");
        productPage.addProductsToCart(product);
        System.out.println("Product added successfully");
        productPage.viewAddedItemsInCart();
        Boolean value = productPage.verifyAddedProductsInCart(product);
        Assert.assertTrue(value);
    }


    @DataProvider(name = "getData")
    public Object[][] getData(){
        return new Object  [] [] {{"apple2026@gmail.com","Apple@123","Iphone"},
                {"lionkingrich@gmail.com","Apple@123","ZARA COAT 3"}};
    }
}
