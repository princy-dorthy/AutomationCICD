package E2E;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageobjects.ConfirmationPage;
import pageobjects.PaymentPage;
import pageobjects.ProductPage;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class PlaceOrderFromJson extends TestBase {


        String cvv = "123";
        String name= "Lionking";
        String country ="India";
        String confirmation="Thankyou for the order.";
        String paymentPageUrl ="https://rahulshettyacademy.com/client/#/dashboard/order";
        String filePath ="/src/test/java/testdata/PurchaseOrder.json";

        @Test(dataProvider = "getData")

        public void placeOrderTest(HashMap<String,String> getData) throws InterruptedException {
            ProductPage productPage =loginPage.loginToApplication(getData.get("email"),getData.get("password"));
            System.out.println("Completed!!");
            productPage.addProductsToCart(getData.get("product"));
            System.out.println("Product added successfully");
            productPage.viewAddedItemsInCart();
            Boolean value =productPage.verifyAddedProductsInCart(getData.get("product"));
            Assert.assertTrue(value);
            PaymentPage paymentPage =productPage.proceedToCheckout(paymentPageUrl);
            paymentPage.enterPaymentDetails(cvv,name);
            paymentPage.selectCountryFromList(country);
            ConfirmationPage confirmationPage= paymentPage.orderPlacement();
            String getMessage =confirmationPage.verifyOrderPlaced();
            Assert.assertEquals(getMessage.toLowerCase(),confirmation.toLowerCase());
            String getProductDetail = confirmationPage.verifyOrderDetailsPage();
            Assert.assertEquals(getProductDetail.toUpperCase(),getData.get("product"));
        }

        @DataProvider(name="getData")
        public Object[][] getData() throws IOException {
            String absolutePath = System.getProperty("user.dir") + filePath;
            List<HashMap<String,String>> getData = getJsonDataToMap(absolutePath);

            return new Object[][]{{getData.get(0)}, {getData.get(1)}};


    }
}
