package com.automationexcersise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexcersise.base.BaseTest;
import com.automationexcersise.config.ConfigReader;
import com.automationexcersise.pages.HomePage;
import com.automationexcersise.pages.LoginPage;

public class LoginTest extends BaseTest{

@Test
    // Test to verify valid login is successful
    public void validLoginTest(){
        // Step 1 - Initialize HomePage and click Signup/Login button
        HomePage homePage = new HomePage(driver);
        homePage.clickSignupLogin();

        // Step 2 - Initialize LoginPage
        LoginPage loginPage = new LoginPage(driver);

        // Step 3 - Read credentials from config and perform login
        loginPage.login(
            ConfigReader.getProperty("validEmail"),
            ConfigReader.getProperty("validPassword")
        );

        // Step 4 - Verify login was successful by checking URL
        String loggedInText = loginPage.getLoggedInUsername();
        Assert.assertTrue(loggedInText.contains("Logged in as"),"Login failed!");

    }

@Test
// Test to verify invalid login shows error message
    public void invalidLoginTest(){

        // Step 1 - Initialize HomePage and click Signup/Login button
        HomePage homePage =new HomePage(driver);
        homePage.clickSignupLogin();

        // Step 2 - Initialize LoginPage
        LoginPage loginPage = new LoginPage(driver);

        // Step 3 - Read credentials from config and perform login
        loginPage.login("don@abc.com","abc@123");

        // Step 4 - Verify login was successful by checking URL
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertEquals(errorMessage, "Your email or password is incorrect!");

    }

}
