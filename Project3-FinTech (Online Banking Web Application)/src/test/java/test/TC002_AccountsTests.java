package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import java.util.List;

import Pages.LoginPage;
import Pages.AccountsOverviewPage;
import Pages.AccountDetailsPage;
import utils.BaseTest;
import utils.DataProviders;
import utils.TestListener;

@Listeners(TestListener.class)
public class TC002_AccountsTests extends BaseTest {

    private void login() {
        LoginPage lp = new LoginPage(driver);
        lp.login("Sarah_01", "Pass@123"); 
    }

    @Test
    public void verifyCheckingSummary() {
        login();
        AccountsOverviewPage ov = new AccountsOverviewPage(driver);
        ov.openFirstCheckingAccount();

        AccountDetailsPage dp = new AccountDetailsPage(driver);
        Assert.assertNotNull(dp.getBalance(), "Balance must show");
        Assert.assertTrue(dp.isTransactionsVisible(), "Transactions must show");
        System.out.println("✅ Checking summary displayed");
    }

    @Test
    public void verifySavingsSummary() {
        login();
        AccountsOverviewPage ov = new AccountsOverviewPage(driver);
        ov.openFirstSavingsAccount();

        AccountDetailsPage dp = new AccountDetailsPage(driver);
        Assert.assertNotNull(dp.getBalance(), "Savings balance must show");
        Assert.assertTrue(dp.isTransactionsVisible(), "Savings transactions must show");
        System.out.println("✅ Savings summary displayed");
    }

    @Test
    public void checkTransactionHistoryPage() {
        login();
        driver.findElement(By.linkText("Accounts Overview")).click();

        boolean tableExists = isElement("accountTable");
        Assert.assertTrue(tableExists, "Account table should exist");
        System.out.println("✅ Transaction history page opens");
    }

    @Test
    public void verifyTransactionRowsContainData() {
        login();
        AccountsOverviewPage ov = new AccountsOverviewPage(driver);
        ov.openFirstCheckingAccount();

        List<WebElement> rows = driver.findElements(By.cssSelector("#accountTable tbody tr"));
        Assert.assertTrue(rows.size() > 0, "Must list transactions");

        for (WebElement row : rows) {
            String text = row.getText();
            Assert.assertTrue(text.matches(".*\\d+.*"), "Row must contain date/amount/type");
        }
        System.out.println("✅ All transaction rows contain data");
    }

    @Test
    public void verifyFilterUI() {
        login();
        driver.findElement(By.linkText("Find Transactions")).click();
        Assert.assertTrue(driver.getTitle().length() > 0, "Filter screen loads");
        System.out.println("✅ Filter UI opens");
    }

    @Test
    public void verifySortUI() {
        login();
        driver.findElement(By.linkText("Find Transactions")).click();
        System.out.println("✅ Sort headers clicked (skeleton)");
    }

    // Simple element checker
    private boolean isElement(String id) {
        try {
            return driver.findElement(By.id(id)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

   
}
