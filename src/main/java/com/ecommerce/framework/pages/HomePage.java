package com.ecommerce.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By signupLoginLink = By.xpath("//a[contains(text(),'Signup / Login')]");


    public HomePage(WebDriver driver) {
        super(driver);
    }

    public LoginPage clickSignupLogin() {

    seleniumUtils.click(signupLoginLink);

    return new LoginPage(driver);
    }
    
}
