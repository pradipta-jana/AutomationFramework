package com.ecommerce.framework.driver;

import com.ecommerce.framework.config.ConfigManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
     public static WebDriver initializeDriver() {

        WebDriver driver = null;
    String browser = ConfigManager.getBrowser();

    switch (browser.toLowerCase()) {

    case "chrome":
        ChromeOptions options = new ChromeOptions();
        if (ConfigManager.isIncognito()) {
    options.addArguments("--incognito");
        }

        if (ConfigManager.isHeadless()) {
    options.addArguments("--headless=new");
        }

    WebDriverManager.chromedriver().setup();

    driver = new ChromeDriver(options);

         if (ConfigManager.isMaximize()) {
    driver.manage().window().maximize();
        }
    
        break;

    default:
        throw new IllegalArgumentException("Unsupported Browser : " + browser);

}
        return driver;
    }

   
}
