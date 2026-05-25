package com.automationexcersise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
        // WebDriver instance to interact with browser
        private WebDriver driver;

        // Locators
        private By loginButton = By.xpath("//a[text()=' Signup / Login']");

        // Constructor
        // Constructor accepts driver from BaseTest and initializes page
        public HomePage (WebDriver driver){
            this.driver=driver;
        }
        // Method to click Signup/Login button
         public void clickSignupLogin() {
        driver.findElement(loginButton).click();
         }


}
