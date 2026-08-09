package com.ecommerce.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

import com.ecommerce.framework.config.ConfigManager;

public class SeleniumUtils {
        private WebDriver driver;

        // Explicit wait for an element to be clickable and then click it
        public SeleniumUtils(WebDriver driver) {
            this.driver = driver;
        }
         public void click(By locator){
            closeAdIfPresent();
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(ConfigManager.getExplicitWait()));
            wait.until(ExpectedConditions.elementToBeClickable(locator));
            new Actions(driver).moveToElement(driver.findElement(locator)).perform();
            driver.findElement(locator).click();
            
         }
         // // special handling for this application's ad
         // public void clickAndHandleAd(By locator) {
         //     try {
         //     click(locator);
         //     } 
         //     catch (ElementClickInterceptedException e) {
         //       closeAdIfPresent();
         //       click(locator);
         //      }

         // }

         // Explicit wait for an element to be visible and then return it
         public boolean isDisplayed(By locator){
            closeAdIfPresent();
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(ConfigManager.getExplicitWait()));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
         }

         // Explicit wait for an element to be visible and then return its text
         public String getText(By locator) {
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(ConfigManager.getExplicitWait()));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return driver.findElement(locator).getText();
         }

         //sendKeys method to send text to an input field
         public void sendKeys(By locator, String text) {
            closeAdIfPresent();
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(ConfigManager.getExplicitWait()));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            driver.findElement(locator).clear();
            driver.findElement(locator).sendKeys(text);
         }

         //Close ad popup if present
         public void closeAdIfPresent() {
             List<WebElement> iframes = driver.findElements(By.tagName("iframe"));

                for (WebElement iframe : iframes) {

                try {

                        driver.switchTo().frame(iframe);

                        List<WebElement> closeButtons =
                              driver.findElements(By.id("dismiss-button"));

                        if (!closeButtons.isEmpty()) {

                           closeButtons.get(0).click();

                           driver.switchTo().defaultContent();

                           continue;
                        }

                        driver.switchTo().defaultContent();

                  } catch (Exception e) {

                        driver.switchTo().defaultContent();
                  }
               }
             }

}
