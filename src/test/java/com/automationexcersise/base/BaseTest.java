package com.automationexcersise.base;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.automationexcersise.config.ConfigReader;

public class BaseTest {
    // protected - accessible by all child test classes that extend BaseTest
    // WebDriver - main Selenium interface to interact with browser
    protected WebDriver driver;

    @BeforeMethod  // Runs automatically before every test method
    public void setUp() {

         // Read browser and url values from config.properties file
         String browser = ConfigReader.getProperty("browser");
         String url = ConfigReader.getProperty("url");

        if(browser.equalsIgnoreCase("chrome"))
            {// Auto downloads and sets up correct chromedriver version
             WebDriverManager.chromedriver().setup();
             // Creates new ChromeOptions instance
             ChromeOptions options = new ChromeOptions();
             // Launch browser in Maximized mode
             options.addArguments("--start-maximized");
             // Launch browser in incognito mode
             options.addArguments("--incognito");
             // Disable popups
             options.addArguments("--disable-notifications");
             options.addArguments("--diaable-popup-blocking");

             // Creates new Chrome browser instance
             driver = new ChromeDriver(options);
             // Set implicit wait for all elements globally
             driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            }
        else if(browser.equalsIgnoreCase("edge"))
            {// Auto downloads and sets up correct edgedriver version
             WebDriverManager.edgedriver().setup();
             // Creates new Edge browser instance
             driver= new EdgeDriver();
            }
        else {
            throw new RuntimeException("Invalid browser: " + browser);
        }

        // // Maximizes browser window for better element visibility
        // driver.manage().window().maximize();

        // Navigate to Application
        driver.get(url);
    }

    @AfterMethod // Runs automatically after every test method
    public void tearDown(){
        // Safety check - prevents NullPointerException if driver failed to initialize
        if (driver !=null){
            // quit() used instead of close() - kills entire driver process completely
            driver.quit();
        }
    }

}