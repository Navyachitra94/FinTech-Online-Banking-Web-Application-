package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Pages.LoginPage;
import Pages.TransferFundsPage;
import utils.BaseTest;
import utils.TestListener;

import java.util.List;

@Listeners(TestListener.class)
public class TC003_TransferFunds extends BaseTest {

    private void loginValidUser() {
        LoginPage loginPage = new LoginPage(driver);
        
        loginPage.login("Sarah_01", "Pass@123");
    }

    private void openTransferFundsPage() {
        driver.findElement(By.linkText("Transfer Funds")).click();
    }

   
    private void selectAccounts(Select from, Select to, boolean sameAccount) {
        List<WebElement> options = from.getOptions();

        if (options.size() == 0) {
            Assert.fail("No accounts available in dropdown to perform transfer.");
        }

        
        String firstValue = options.get(0).getAttribute("value");

        if (!sameAccount && options.size() > 1) {
           
            from.selectByIndex(0);
            to.selectByIndex(1);
        } else {
          
            from.selectByValue(firstValue);
            to.selectByValue(firstValue);
        }
    }

  
    @Test
    public void transferFundsBetweenValidAccounts() {
        loginValidUser();
        openTransferFundsPage();

        TransferFundsPage transferPage = new TransferFundsPage(driver);

        Select from = new Select(driver.findElement(By.id("fromAccountId")));
        Select to   = new Select(driver.findElement(By.id("toAccountId")));

       
        selectAccounts(from, to, false);

        transferPage.enterAmount("100");
        transferPage.clickTransfer();

        String msg = transferPage.getConfirmationMessage().toLowerCase();
        System.out.println("Success message: " + msg);

        Assert.assertTrue(
                msg.contains("has been transferred")
                        || msg.contains("transfer complete")
                        || msg.contains("success"),
                "Expected success confirmation after valid transfer, but got: " + msg
        );
    }

   
    @Test
    public void transferFundsWithInsufficientBalance() {
        loginValidUser();
        openTransferFundsPage();

        TransferFundsPage transferPage = new TransferFundsPage(driver);

        Select from = new Select(driver.findElement(By.id("fromAccountId")));
        Select to   = new Select(driver.findElement(By.id("toAccountId")));

      
        selectAccounts(from, to, false);

        
        transferPage.enterAmount("99999999");
        transferPage.clickTransfer();

        String msg = transferPage.getConfirmationMessage().toLowerCase();
        System.out.println("Insufficient balance message: " + msg);

      
        Assert.assertFalse(
                msg.contains("has been transferred"),
                "Transfer should not succeed with insufficient balance."
        );
       
    }

  
    @Test
    public void transferFundsWithEmptyFields() {
        loginValidUser();
        openTransferFundsPage();

        TransferFundsPage transferPage = new TransferFundsPage(driver);

       
        transferPage.clickTransfer();

        String msg = transferPage.getConfirmationMessage().toLowerCase();
        System.out.println("Empty fields message: " + msg);

      
        Assert.assertFalse(
                msg.contains("has been transferred"),
                "Transfer should not succeed when amount is empty."
        );
    }

   
    @Test
    public void transferToSameAccount() {
        loginValidUser();
        openTransferFundsPage();

        TransferFundsPage transferPage = new TransferFundsPage(driver);

        Select from = new Select(driver.findElement(By.id("fromAccountId")));
        Select to   = new Select(driver.findElement(By.id("toAccountId")));

     
        selectAccounts(from, to, true);

        transferPage.enterAmount("50");
        transferPage.clickTransfer();

        String msg = transferPage.getConfirmationMessage().toLowerCase();
        System.out.println("Same account message: " + msg);

     
        Assert.assertFalse(
                msg.contains("has been transferred"),
                "Transfer should not be treated as successful when from and to accounts are the same."
        );
    }
}
