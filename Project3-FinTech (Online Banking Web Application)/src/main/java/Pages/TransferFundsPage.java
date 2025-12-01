package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransferFundsPage {

    private WebDriver driver;

    private By amountField       = By.id("amount");
    private By fromAccountSelect = By.id("fromAccountId");
    private By toAccountSelect   = By.id("toAccountId");
    private By transferButton    = By.cssSelector("input[type='submit'][value='Transfer']");
    private By confirmationMsg   = By.cssSelector("#rightPanel h1, #rightPanel p");

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterAmount(String amount) {
        driver.findElement(amountField).clear();
        driver.findElement(amountField).sendKeys(amount);
    }

    public void selectFromAccount(String value) {
        org.openqa.selenium.support.ui.Select select =
            new org.openqa.selenium.support.ui.Select(driver.findElement(fromAccountSelect));
        select.selectByValue(value);
    }

    public void selectToAccount(String value) {
        org.openqa.selenium.support.ui.Select select =
            new org.openqa.selenium.support.ui.Select(driver.findElement(toAccountSelect));
        select.selectByValue(value);
    }

    public void clickTransfer() {
        driver.findElement(transferButton).click();
    }

    public String getConfirmationMessage() {
        return driver.findElement(confirmationMsg).getText();
    }
}
