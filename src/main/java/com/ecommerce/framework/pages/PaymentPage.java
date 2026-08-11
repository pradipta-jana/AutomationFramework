package com.ecommerce.framework.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage extends BasePage {

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    private By nameOnCardInput = By.xpath("//input[@data-qa='name-on-card']");
    private By cardNumberInput = By.xpath("//input[@data-qa='card-number']");
    private By cvcInput = By.xpath("//input[@data-qa='cvc']");
    private By expiryMonthInput = By.xpath("//input[@data-qa='expiry-month']");
    private By expiryYearInput = By.xpath("//input[@data-qa='expiry-year']");
    private By payAndConfirmOrderButton = By.xpath("//button[contains(text(),'Pay and Confirm Order')]");
    private By orderConfirmationMessage = By.xpath("//h2[@data-qa='order-placed']/b");

    protected Logger logger = LogManager.getLogger(PaymentPage.class);

    public void enterNameOnCard(String name) {
        seleniumUtils.sendKeys(nameOnCardInput, name);
        logger.info("Entering payment details");
    }

    public void enterCardNumber(String cardNumber) {
        seleniumUtils.sendKeys(cardNumberInput, cardNumber);
       
    }

    public void enterCVC(String cvc) {
        seleniumUtils.sendKeys(cvcInput, cvc);
    }

    public void enterExpiryMonth(String month) {
        seleniumUtils.sendKeys(expiryMonthInput, month);
    }

    public void enterExpiryYear(String year) {
        seleniumUtils.sendKeys(expiryYearInput, year);
    }

    public void clickPayAndConfirmOrder() {
        seleniumUtils.click(payAndConfirmOrderButton);
        logger.info("Submitting payment and confirming order");
    }

    public String getOrderConfirmationMessage() {
        return seleniumUtils.getText(orderConfirmationMessage);
    }
    


}
