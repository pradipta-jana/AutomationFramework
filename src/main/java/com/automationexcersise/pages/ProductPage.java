package com.automationexcersise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
        // WebDriver instance to interact with browser
        private WebDriver driver;
        
        //Locators
        private By productButton = By.xpath("//a[text()=' Products']");
        private By searchBar = By.xpath("//input[@id=\"search_product\"]");
        private By submitSearch = By.xpath("//button[@id='submit_search']");
        private By firstSearchResult = By.xpath("(//a[@href='/product_details/1'])[1]//*");
        

        // Constructor
        // Constructor accepts driver from BaseTest and initializes page
        public ProductPage (WebDriver driver){
                this.driver=driver;
        }

        // Method to click on Product Option
        public void clickProductButton(){
            driver.findElement(productButton).click();
        }

        // Method to incert test in Search Field
        public void enterSearchText(String productKey){
            driver.findElement(searchBar).sendKeys(productKey);

        }

        // Method to click on Search Icon
        public void clickSearchButton(){
            driver.findElement(submitSearch).click();
        }

        //Is search result displayed
        public boolean isSearchResultDisplayed() {
            return driver.findElement(firstSearchResult).isDisplayed();
        }


        // Methode to click on first search result
        public void clickFirstResult(){
            driver.findElement(firstSearchResult).click();
        }

}
