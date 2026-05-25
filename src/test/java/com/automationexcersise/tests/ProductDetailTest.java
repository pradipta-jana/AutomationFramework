package com.automationexcersise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexcersise.base.BaseTest;
import com.automationexcersise.config.ConfigReader;
import com.automationexcersise.pages.HomePage;
import com.automationexcersise.pages.LoginPage;
import com.automationexcersise.pages.ProductDetailPage;
import com.automationexcersise.pages.ProductPage;

public class ProductDetailTest extends BaseTest{
       
    @Test
    public void verifyProductDetailAndAddToCart(){
    //Initialize HomePage/LoginPage
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);

    //Initialize ProductPage
        ProductDetailPage productDetailPage = new ProductDetailPage(driver);

    //Login to the page
        homePage.clickSignupLogin();
        loginPage.login(
            ConfigReader.getProperty("validEmail"),
            ConfigReader.getProperty("validPassword")
        );
        productPage.clickProductButton();

    //Enter search key
        productPage.enterSearchText(ConfigReader.getProperty("searchProduct"));

    //Click on search icon
        productPage.clickSearchButton();

    //Validate if search result displayed
        Assert.assertTrue(productPage.isSearchResultDisplayed(), "Search results not displayed!");

    //Click on search result
        productPage.clickFirstResult();

    //Validate if product details displayed
        Assert.assertTrue(driver.getCurrentUrl().contains("product_details"), "Unable to load Product Detail page");
    
    //Verify product name is displayed
    String productName=productDetailPage.getProductName();
    Assert.assertNotNull(productName, "Product name missing");
    System.out.println("Product Name : " + productName);

    //Verify product price is displayed
    String productPrice=productDetailPage.getProductPrice();
    Assert.assertNotNull(productPrice, "Product price missing");
    System.out.println("Product Price : " + productPrice);

    //Set product quantity
    productDetailPage.setProductQuantity("2");

    //Click add to cart
    productDetailPage.addToCartButton();

    //Click on continue
    productDetailPage.clickContinueShopping();

    //Verify product detail page
    Assert.assertTrue(driver.getCurrentUrl().contains("product_details"),"Not on product detail page!");


    }


}
