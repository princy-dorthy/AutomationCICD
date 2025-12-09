package E2E;

import base.BaseTest;
import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.*;

import java.io.IOException;

public class EcomOrderTest extends TestBase {

    String user ="lionkingrich@gmail.com";
    String password ="Apple@123";
    String url ="https://rahulshettyacademy.com/client";
    String product ="IPHONE 13 PRO";
    String paymentPageUrl ="https://rahulshettyacademy.com/client/#/dashboard/order";
    String cvv = "123";
    String name= "Lionking";
    String country ="India";
    String confirmation="Thankyou for the order.";
    OrderDeatilsPage orderDeatilsPage = new OrderDeatilsPage(driver);

    @Test  (groups = {"order"} )
    public void placeOrder() throws InterruptedException, IOException {
        ProductPage productPage =loginPage.loginToApplication(user,password);
        System.out.println("Completed!!");
        productPage.addProductsToCart(product);
        System.out.println("Product added successfully");
        productPage.viewAddedItemsInCart();
        Boolean value =productPage.verifyAddedProductsInCart(product);
        Assert.assertTrue(value);
        PaymentPage paymentPage =productPage.proceedToCheckout(paymentPageUrl);
        paymentPage.enterPaymentDetails(cvv,name);
        paymentPage.selectCountryFromList(country);
        ConfirmationPage confirmationPage= paymentPage.orderPlacement();
        String getMessage =confirmationPage.verifyOrderPlaced();
        Assert.assertEquals(getMessage.toLowerCase(),confirmation.toLowerCase());
        String getProductDetail = confirmationPage.verifyOrderDetailsPage();
        Assert.assertEquals(getProductDetail.toUpperCase(),product);

    }

    @Test(dependsOnMethods = {"placeOrder"})
    public void verifyOrderDetailsPage(){
       loginPage.loginToApplication(user,password);
        System.out.println("Completed!!");
        orderDeatilsPage.navigateToOrders();
        Assert.assertTrue(orderDeatilsPage.verifyProductName(product));
        System.out.println("Order page Verified!!");
    }

}
