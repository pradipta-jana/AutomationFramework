package com.ecommerce.framework.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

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
    private By continueShoppingButton = By.xpath("//button[contains(.,'Continue Shopping')]");


    protected Logger logger = LogManager.getLogger(ProductPage.class);
    
     public void searchProduct(String productName){
        seleniumUtils.sendKeys(searchInput, productName);
        seleniumUtils.click(searchButton);  
        logger.info("Product search for: " + productName);     
    }

    public boolean isProductDisplayed() {
         return seleniumUtils.isDisplayed(viewProduct);
    }

    public void viewProduct() {
        seleniumUtils.click(viewProduct);
        logger.info("Viewing product details");
    }

    public double getProductPrice() {
        String displayedPrice = seleniumUtils.getText(productPrice);
        double price = Double.parseDouble(displayedPrice.replace("Rs. ", "").trim());
        logger.info("Product price retrieved: " + price);
        return price;
    }

    public void setQuantity(int quantity) {
        seleniumUtils.sendKeys(productQuantityInput, String.valueOf(quantity));
        logger.info("Setting product quantity to: " + quantity);
    }

    public void addProductToCart() {
        seleniumUtils.click(addToCartButton);
        logger.info("Adding product to cart");
        seleniumUtils.click(continueShoppingButton);
    }


}
