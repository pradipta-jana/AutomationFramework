package com.automationexcersise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    //Initializing WebDriver instance to interact with browser
    private WebDriver driver;

    //Locators for Cart Page elements can be added here as needed
    private By itemDescription = By.xpath("//td[@class='cart_description']");
    private By itemPrice = By.xpath("//td[@class='cart_price']");
    private By itemQuantity = By.xpath("//td[@class='cart_quantity']");
    private By itemTotal = By.xpath("//td[@class='cart_total']");
    private By proceedToCheckoutButton = By.xpath("//a[contains(text(),'Proceed To Checkout')]");
    
    // Constructor
    // Constructor accepts driver from BaseTest and initializes page
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }   

    // Action Methods for Cart Page can be added here as needed
    // Method to get item description from cart
    public String getItemDescription() {
        return driver.findElement(itemDescription).getText();
    }

    // Method to get item price from cart
    public String getItemPrice() {
        return driver.findElement(itemPrice).getText();
    }

    // Method to get item quantity from cart
    public String getItemQuantity() {
        return driver.findElement(itemQuantity).getText();
    }

    // Method to get item total from cart
    public String getItemTotal() {
        return driver.findElement(itemTotal).getText();
    }

    // Method to click Proceed To Checkout button
    public void clickProceedToCheckout() {
        driver.findElement(proceedToCheckoutButton).click();
    }   
}
