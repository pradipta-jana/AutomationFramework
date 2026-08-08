package com.ecommerce.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import com.ecommerce.framework.config.ConfigManager;

public class SeleniumUtils {
        private WebDriver driver;

        // Explicit wait for an element to be clickable and then click it
        public SeleniumUtils(WebDriver driver) {
            this.driver = driver;
        }
         public void click(By locator){
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(ConfigManager.getExplicitWait()));
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
         }

         // Explicit wait for an element to be visible and then return it
         public boolean isDisplayed(By locator){
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(ConfigManager.getExplicitWait()));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
         }

         //sendKeys method to send text to an input field
         public void sendKeys(By locator, String text) {
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(ConfigManager.getExplicitWait()));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);
         }

}
