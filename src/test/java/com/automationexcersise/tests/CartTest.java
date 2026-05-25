package com.automationexcersise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexcersise.base.BaseTest;
import com.automationexcersise.config.ConfigReader;
import com.automationexcersise.pages.CartPage;
import com.automationexcersise.pages.HomePage;
import com.automationexcersise.pages.LoginPage;
import com.automationexcersise.pages.ProductDetailPage;


public class CartTest extends BaseTest {
    @Test
    public void verifyCartFunctionality(){
    
    //Initialize HomePage/LoginPage
    HomePage homePage = new HomePage(driver);
    LoginPage loginPage = new LoginPage(driver);
    ProductDetailPage productDetailPage = new ProductDetailPage(driver);

    //Lets check if we are on the correct page by validating the URL contains "view_cart"
    if(driver.getCurrentUrl().contains("view_cart")){
        System.out.println("You are on the Cart page");
    } else {
        // Launch the application and perform login
        homePage.clickSignupLogin();
        loginPage.login(
            ConfigReader.getProperty("validEmail"),
            ConfigReader.getProperty("validPassword")
        );
        // Navigate to cart
        productDetailPage.clickCartButton();
        System.out.println("Navigated to Cart page");
    }



    // Initialize CartPage
    CartPage cartPage =new CartPage(driver);

    // Validate if item description is displayed in cart
    String itemDescription = cartPage.getItemDescription();
    Assert.assertNotNull(itemDescription, "Item description is missing in the cart");
    System.out.println("Item Description : " + itemDescription);
    // Validate if item price is displayed in cart
    String itemPrice = cartPage.getItemPrice();
    Assert.assertNotNull(itemPrice, "Item price is missing in the cart");
    System.out.println("Item Price : " + itemPrice);
    // Validate if item quantity is displayed in cart
    String itemQuantity = cartPage.getItemQuantity();
    Assert.assertNotNull(itemQuantity, "Item quantity is missing in the cart");
    System.out.println("Item Quantity : " + itemQuantity);
    // Validate if item total is displayed in cart  
    String itemTotal = cartPage.getItemTotal();
    Assert.assertNotNull(itemTotal, "Item total is missing in the cart");
    System.out.println("Item Total : " + itemTotal);
    // Click on Proceed To Checkout button
    cartPage.clickProceedToCheckout();
    // Validate if navigated to checkout page
    Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "Unable to navigate to Checkout page");
    }

}
