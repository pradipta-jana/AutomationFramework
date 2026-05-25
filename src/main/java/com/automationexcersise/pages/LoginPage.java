package com.automationexcersise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    
        // WebDriver instance to interact with browser
        private WebDriver driver;

        // Locators
        private By emailField = By.xpath("//input[@data-qa='login-email']");
        private By passwordField = By.xpath("//input[@data-qa='login-password']");
        private By loginButton = By.xpath("//button[@data-qa='login-button']");
        private By errorMessage = By.xpath("//p[contains(text(),'Your email or password is incorrect')]");

        // Locator for logged in username text
        private By loggedInUser = By.xpath("//a[contains(text(),' Logged in as ')]");

        // --- Constructor ---
        // Constructor accepts driver from BaseTest and initializes page
        public LoginPage(WebDriver driver){
            this.driver=driver;
        }
        // --- Action Methods ---
        // Method to enter email address
        public void enterEmail(String email){
            driver.findElement(emailField).sendKeys(email);
        }
        // Method to enter password
        public void enterPassword(String password){
            driver.findElement(passwordField).sendKeys(password);
        }
        //Methode to click Login Button
        public void clickLoginButton(){
            driver.findElement(loginButton).click();
        }

         // Method to perform complete login in one step
        public void login(String email, String password){
            enterEmail(email);
            enterPassword(password);
            clickLoginButton();
         }

        // Method to get logged in username text
        public String getLoggedInUsername(){
            return driver.findElement(loggedInUser).getText();
            }

         // Method to get error message text when login fails
        public String getErrorMessage(){
            return driver.findElement(errorMessage).getText();
        } 
}
