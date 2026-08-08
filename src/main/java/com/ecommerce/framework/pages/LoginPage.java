package com.ecommerce.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

 private By loginHeading = By.xpath("//h2[text()='Login to your account']");
 private By emailInput = By.xpath("//input[@data-qa='login-email']");
 private By passwordInput = By.xpath("//input[@data-qa='login-password']");
 private By loginButton = By.xpath("//button[@data-qa='login-button']");
 private By loginErrorMessage = By.xpath("//p[text()='Your email or password is incorrect!']");
 

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoginPageDisplayed() {
        return seleniumUtils.isDisplayed(loginHeading);
    }
    public void enterEmail(String email) {
        seleniumUtils.sendKeys(emailInput, email);
    }
    public void enterPassword(String password) {
        seleniumUtils.sendKeys(passwordInput, password);
    }
    public void clickLoginButton() {
        seleniumUtils.click(loginButton);
    }
    public boolean isLoginErrorMessageDisplayed() {
        return seleniumUtils.isDisplayed(loginErrorMessage);
    }
   
    
}
