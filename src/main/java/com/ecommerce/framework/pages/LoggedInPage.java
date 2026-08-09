package com.ecommerce.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoggedInPage extends BasePage {

   private By logoutButton = By.xpath("//a[contains(text(),'Logout')]");
   private By productsLink = By.xpath("//a[contains(text(),'Products')]");
  
   

    public LoggedInPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLogoutButtonDisplayed() {
        return seleniumUtils.isDisplayed(logoutButton);
    }

    public void clickLogoutButton() {
        seleniumUtils.click(logoutButton);
    }
    
    public void clickProductsLink() {
        seleniumUtils.click(productsLink);
    }


}
