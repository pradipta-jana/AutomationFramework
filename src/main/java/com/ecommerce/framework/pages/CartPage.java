package com.ecommerce.framework.pages;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    private By cartButton = By.xpath("//a[contains(text(),'Cart')]");
    private By cartTotal = By.xpath("(//p[@class='cart_total_price'])[last()]");
    private By proceedToCheckoutButton = By.xpath("//a[contains(text(),'Proceed To Checkout')]");
    private By contactNumber = By.xpath("//ul[@id='address_delivery']//li[contains(@class,'address_phone')]");
    private By placeOrderButton = By.xpath("//a[contains(text(),'Place Order')]");
    private By emptyCartMessage = By.xpath("//span[@id='empty_cart']");
    private By deleteCartItemButton = By.xpath("//a[@class='cart_quantity_delete']");
    

    protected Logger logger = LogManager.getLogger(CartPage.class);

    public void navigateToCart() {
        seleniumUtils.click(cartButton);
        logger.info("Navigating to Cart page");
    }

    public void proceedToCheckout() {
        seleniumUtils.click(proceedToCheckoutButton);
        logger.info("Proceeding to checkout");
    }

    public void deleteCartItem() {
        logger.info("Clearing existing cart item");
        List<WebElement> deleteButtons = driver.findElements(deleteCartItemButton);
        if (!deleteButtons.isEmpty()) {
            for (WebElement deleteButton : deleteButtons) {
                deleteButton.click();
          }}
    }

    public boolean isCartEmpty() {
        return seleniumUtils.isDisplayed(emptyCartMessage);
    }

    public boolean isDeliveryAddressDisplayed() {
         return seleniumUtils.isDisplayed(contactNumber);
    }

    public double getCartTotal() {
        seleniumUtils.isDisplayed(cartTotal);
        String displayedTotal = seleniumUtils.getText(cartTotal);
        double total = Double.parseDouble(displayedTotal.replace("Rs. ", "").trim());
        logger.info("Cart total amount: " + total);
        return total;
    }

    public void clickPlaceOrder() {
        seleniumUtils.click(placeOrderButton);
        logger.info("Placing order");
    }

    


}
