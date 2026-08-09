package com.ecommerce.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ProductPage extends BasePage {
   
    public ProductPage(WebDriver driver) {
        super(driver);
    }

    private By searchInput = By.id("search_product");
    private By searchButton = By.id("submit_search");

    private By viewProduct = By.xpath("(//a[contains(text(),'View Product')])[1]");
    private By productPrice = By.xpath("//div[@class='product-information']//span[contains(text(),'Rs.')]");
    private By productQuantityInput = By.xpath("//input[@id='quantity']");
    private By addToCartButton = By.xpath("//button[contains(.,'Add to cart')]");

     public boolean searchProduct(String productName){

        seleniumUtils.sendKeys(searchInput, productName);
        seleniumUtils.click(searchButton);
        By searchResults = By.xpath("(//div[@class='productinfo text-center']/p)[1]");

        Assert.assertTrue(seleniumUtils.isDisplayed(searchResults),"Search result is not displayed");
        Assert.assertTrue(driver.findElement(searchResults).getText().contains(productName),"Product was not found");
        
        seleniumUtils.click(viewProduct);
        return true;
        
    }

    public void addProductToCart(int productQuantity) {
        String displayedPrice = seleniumUtils.getText(productPrice);
        seleniumUtils.sendKeys(productQuantityInput, String.valueOf(productQuantity));
        seleniumUtils.click(addToCartButton);
        System.out.println("Product added to cart with quantity: " + productQuantity + " and price: " + displayedPrice);
    }

}
