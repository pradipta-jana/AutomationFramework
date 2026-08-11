package com.ecommerce.framework.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoggedInPage extends BasePage {

   private By logoutButton = By.xpath("//a[contains(text(),'Logout')]");
   private By productsLink = By.xpath("//a[contains(text(),'Products')]");
  
   
    protected Logger logger = LogManager.getLogger(LoggedInPage.class);


    public LoggedInPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLogoutButtonDisplayed() {
        return seleniumUtils.isDisplayed(logoutButton);
    }

    public void clickLogoutButton() {
        seleniumUtils.click(logoutButton);
        logger.info("Logging out user");
    }
    
    public void clickProductsLink() {
        seleniumUtils.click(productsLink);
        logger.info("Navigating to Products page");
    }


}
