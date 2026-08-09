package com.ecommerce.framework.sanity;

import org.testng.annotations.Test;

import org.testng.Assert;
import com.ecommerce.framework.base.BaseTest;
import com.ecommerce.framework.config.ConfigReader;
import com.ecommerce.framework.pages.HomePage;
import com.ecommerce.framework.pages.LoggedInPage;
import com.ecommerce.framework.pages.LoginPage;
import com.ecommerce.framework.pages.ProductPage;

public class SanityE2E extends BaseTest {

    @Test
    public void testE2EFlow() {
         // Launch the application and navigate to the login page
       HomePage homePage = new HomePage(driver);
       homePage.clickSignupLogin();
        // Enter valid credentials and log in
       LoginPage loginPage = new LoginPage(driver);
       loginPage.enterEmail(ConfigReader.getProperty("username"));
       loginPage.enterPassword(ConfigReader.getProperty("password"));
       loginPage.clickLoginButton();
        // Verify that the user is logged in successfully
        LoggedInPage loggedInPage = new LoggedInPage(driver);
        Assert.assertTrue(loggedInPage.isLogoutButtonDisplayed(), "Logout button is not displayed, login might have failed");
        loggedInPage.clickProductsLink();
        ProductPage productPage = new ProductPage(driver);
        productPage.searchProduct("Blue Top");
        productPage.addProductToCart(2);

    }
    
}
