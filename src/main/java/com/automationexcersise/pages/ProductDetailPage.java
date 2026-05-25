package com.automationexcersise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailPage {
    // WebDriver instance to interact with browser
    private WebDriver driver;
    public ProductDetailPage(WebDriver driver) {
    this.driver = driver;
    }
    // Locators
    private By addToCart = By.xpath("//button[@class='btn btn-default cart']");
    private By continueShopping = By.xpath("//button[text()='Continue Shopping']");
    private By cartButton = By.xpath("//a[text()=' Cart']");
    private By productName = By.xpath("//div[@class='product-information']//h2");
    private By productPrice = By.xpath("//div[@class='product-information']//span//span");
    private By productQuantity = By.xpath("//input[@name='quantity']");

    //Methode to get product name
    public String getProductName(){
        return driver.findElement(productName).getText();
    }
    //Methode to get product price
    public String getProductPrice(){
        return driver.findElement(productPrice).getText();
    }
    //Methode to set product quantity
    public void setProductQuantity(String quantity){
        //Clear exisitng quantity
        driver.findElement(productQuantity).clear();
        //Enter new quantity
        driver.findElement(productQuantity).sendKeys(quantity);
    }
    //Methode to click add to cart button
    public void addToCartButton(){
        driver.findElement(addToCart).click();
    }
    //Methode to click continue
    public void clickContinueShopping(){
        driver.findElement(continueShopping).click();
    }
    //Methode to click on Cart button
    public void clickCartButton(){
        driver.findElement(cartButton).click();
    }

}
