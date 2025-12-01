package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountsOverviewPage {

    private WebDriver driver;

    private By accountsOverviewHeader = By.cssSelector("h1.title");
    private By firstCheckingAccount   = By.xpath("//table[@id='accountTable']//tr[td[contains(text(),'CHECKING')]][1]/td[1]/a");
    private By firstSavingsAccount    = By.xpath("//table[@id='accountTable']//tr[td[contains(text(),'SAVINGS')]][1]/td[1]/a");
    private By accountBalance         = By.id("balance"); // adjust selector after inspecting page
    private By transactionsTable      = By.id("transactionTable"); // adjust

    public AccountsOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isAt() {
        return driver.findElement(accountsOverviewHeader).isDisplayed();
    }

    public void openFirstCheckingAccount() {
        driver.findElement(firstCheckingAccount).click();
    }

    public void openFirstSavingsAccount() {
        driver.findElement(firstSavingsAccount).click();
    }

    public String getAccountBalance() {
        return driver.findElement(accountBalance).getText();
    }

    public boolean isTransactionTableDisplayed() {
        return driver.findElement(transactionsTable).isDisplayed();
    }
}
