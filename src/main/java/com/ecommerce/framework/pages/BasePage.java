package com.ecommerce.framework.pages;

import org.openqa.selenium.WebDriver;
import com.ecommerce.framework.utils.SeleniumUtils;

public class BasePage {
    protected WebDriver driver;
    protected SeleniumUtils seleniumUtils;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.seleniumUtils = new SeleniumUtils(driver);
    }

}
