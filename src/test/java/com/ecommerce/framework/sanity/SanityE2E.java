package com.ecommerce.framework.sanity;

import org.testng.annotations.Test;

import org.testng.Assert;
import com.ecommerce.framework.base.BaseTest;
import com.ecommerce.framework.config.ConfigReader;
import com.ecommerce.framework.pages.CartPage;
import com.ecommerce.framework.pages.HomePage;
import com.ecommerce.framework.pages.LoggedInPage;
import com.ecommerce.framework.pages.LoginPage;
import com.ecommerce.framework.pages.PaymentPage;
import com.ecommerce.framework.pages.ProductPage;
import com.ecommerce.framework.utils.ExcelUtil;

public class SanityE2E extends BaseTest {

    
    @Test
    public void testE2EFlow() {
        int rowCount = ExcelUtil.getRowCount("ProductDetails");
        System.out.println("Number of products in Excel sheet: " + rowCount);
        // Launch application and navigate to login
        HomePage homePage = new HomePage(driver);
        homePage.clickSignupLogin();

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(ConfigReader.getProperty("username"));
        loginPage.enterPassword(ConfigReader.getProperty("password"));
        loginPage.clickLoginButton();

        // Verify login
        LoggedInPage loggedInPage = new LoggedInPage(driver);

        Assert.assertTrue(
                loggedInPage.isLogoutButtonDisplayed(),
                "Logout button is not displayed, login might have failed"
        );

        CartPage cartPage = new CartPage(driver);
        cartPage.navigateToCart();
        cartPage.deleteCartItem(); 
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart is not empty after deleting items");
        
        // Calculate expected cart total
        double expectedTotal = 0;

        for (int i = 1; i < rowCount; i++) {
             String productName = ExcelUtil.getCellData("ProductDetails","Product" + i,1);
            int quantity = Integer.parseInt(ExcelUtil.getCellData("ProductDetails","Product" + i,2));
            expectedTotal += addProduct(productName, quantity);
            }

        // Navigate to cart and verify total        
        cartPage.navigateToCart();
        cartPage.proceedToCheckout();

        double actualTotal = cartPage.getCartTotal();
        Assert.assertEquals(actualTotal, expectedTotal,"Cart total does not match expected total");
        Assert.assertTrue(cartPage.isDeliveryAddressDisplayed(),"Delivery address is not displayed");

        cartPage.clickPlaceOrder();

        PaymentPage paymentPage = new PaymentPage(driver);

        paymentPage.enterNameOnCard(ConfigReader.getProperty("sample.card.name"));
        System.out.println("Entering card number");
        paymentPage.enterCardNumber(ConfigReader.getProperty("sample.card.number"));
        System.out.println("Entering CVC");
        paymentPage.enterCVC(ConfigReader.getProperty("sample.card.cvc"));
        paymentPage.enterExpiryMonth(ConfigReader.getProperty("sample.card.expiry.month"));
        paymentPage.enterExpiryYear(ConfigReader.getProperty("sample.card.expiry.year"));
        paymentPage.clickPayAndConfirmOrder();
        Assert.assertTrue(paymentPage.getOrderConfirmationMessage().equalsIgnoreCase("Order Placed!"), "Order confirmation message is not as expected");
       
        loggedInPage.clickLogoutButton();
        Assert.assertTrue(homePage.isLoginButtonDisplayed(), "Login button is not displayed after logout");
    }


    private double addProduct(String productName, int quantity) {

        LoggedInPage loggedInPage = new LoggedInPage(driver);
        loggedInPage.clickProductsLink();

        ProductPage productPage = new ProductPage(driver);

        productPage.searchProduct(productName);

        Assert.assertTrue(
                productPage.isProductDisplayed(),
                productName + " is not displayed in search results"
        );

        productPage.viewProduct();

        double price = productPage.getProductPrice();

        productPage.setQuantity(quantity);
        productPage.addProductToCart();

        return price * quantity;
    }

    
}
