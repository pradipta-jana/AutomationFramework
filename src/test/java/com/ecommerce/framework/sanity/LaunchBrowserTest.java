package com.ecommerce.framework.sanity;


import org.testng.annotations.Test;
import org.testng.Assert;
import com.ecommerce.framework.pages.HomePage;
import com.ecommerce.framework.pages.LoggedInPage;
import com.ecommerce.framework.pages.LoginPage;
import com.ecommerce.framework.base.BaseTest;

public class LaunchBrowserTest extends BaseTest {

    @Test(enabled = false)
    public void verifyLoginPage() {
        HomePage homePage = new HomePage(driver);    
        homePage.clickSignupLogin();

        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
    }
    @Test
    public void verifyLoginFunctionality() {

        HomePage homePage = new HomePage(driver);    
        homePage.clickSignupLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("abcd@123456");
        loginPage.enterPassword("abcd@123456");
        loginPage.clickLoginButton();
        
        LoggedInPage loggedInPage = new LoggedInPage(driver);
        Assert.assertTrue(loggedInPage.isLogoutButtonDisplayed(), "Logout button is not displayed, login might have failed");

    }   
}
