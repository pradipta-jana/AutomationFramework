package com.ecommerce.framework.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    protected Logger logger = LogManager.getLogger(HomePage.class);
    private By signupLoginLink = By.xpath("//a[contains(text(),'Signup / Login')]");

    
    public HomePage(WebDriver driver) {
        super(driver);
    }

    public LoginPage clickSignupLogin() {
        logger.info("Navigating to Signup/Login page");
        seleniumUtils.click(signupLoginLink);
    return new LoginPage(driver);

    }

    public boolean isLoginButtonDisplayed() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isLoginButtonDisplayed'");
    }
    
}
