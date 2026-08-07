package com.ecommerce.framework.sanity;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import org.testng.Assert;
import com.ecommerce.framework.config.ConfigManager;
import com.ecommerce.framework.driver.DriverFactory;

public class LaunchBrowserTest {
    @Test
    public void launchBrowser() {
        WebDriver driver = DriverFactory.initializeDriver();
        driver.get(ConfigManager.getBaseUrl());
        System.out.println(driver.getTitle());
        Assert.assertEquals(driver.getTitle(), "Automation Exercise");
        driver.quit();
    }
}
