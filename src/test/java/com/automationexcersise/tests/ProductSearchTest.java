package com.automationexcersise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexcersise.base.BaseTest;
import com.automationexcersise.config.ConfigReader;
import com.automationexcersise.pages.HomePage;
import com.automationexcersise.pages.LoginPage;
import com.automationexcersise.pages.ProductPage;

public class ProductSearchTest extends BaseTest{
 @Test    
        public void searchProductTest() throws Exception{
            //Initialize HomePage/LoginPage
            HomePage homePage = new HomePage(driver);
            LoginPage loginPage = new LoginPage(driver);
            //Initialize ProductPage
            ProductPage productPage = new ProductPage(driver);

            // Login first
            homePage.clickSignupLogin();
            loginPage.login( ConfigReader.getProperty("validEmail"),
            ConfigReader.getProperty("validPassword")
            );

            //Click on Product Button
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
        }


}
