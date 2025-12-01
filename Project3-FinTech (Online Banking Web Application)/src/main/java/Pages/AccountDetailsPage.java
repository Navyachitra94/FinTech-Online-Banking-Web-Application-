package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AccountDetailsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By balanceLocator = By.id("availableBalance"); // adjust if different
    private By transactionsTable = By.id("transactionTable");

    public AccountDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getBalance() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(balanceLocator)).getText();
        } catch (Exception e) {
            return null;
        }
    }

    public boolean isTransactionsVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(transactionsTable)).isDisplayed();
        } catch (Exception e) { return false; }
    }
}
