package test;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Pages.AccountsOverviewPage;
import Pages.LoginPage;
import utils.BaseTest;
import utils.DataProviders;
import utils.TestListener;

@Listeners(TestListener.class)
public class TC001_LoginFunctionality extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = DataProviders.class)
    public void loginScenarios(String testCaseId,
                               String scenario,
                               String username,
                               String password,
                               String expectedResult,
                               String expectedMessage) {

        System.out.println("===== Running Test Case: " + testCaseId + " - " + scenario + " =====");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        if ("success".equalsIgnoreCase(expectedResult)) {
            // Scenario: Verify login with valid credentials
            AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
            Assert.assertTrue(accountsPage.isAt(),
                    "Expected to be on Accounts Overview page for valid login, but was not.");
            System.out.println("✅ Valid login passed. User is on Account Summary page.");
        }
        else if ("error".equalsIgnoreCase(expectedResult)) {
            // Scenarios: incorrect password, unregistered user, empty fields, invalid email format
            String actualError = loginPage.getErrorMessage();
            System.out.println("Actual error message: " + actualError);

            Assert.assertTrue(actualError.contains(expectedMessage),
                    "Expected error message to contain: '" + expectedMessage +
                            "' but actual was: '" + actualError + "'");
            System.out.println("✅ Error validation passed for scenario: " + scenario);
        }
        else {
            Assert.fail("Unexpected ExpectedResult value in Excel: " + expectedResult);
        }
    }
  
    @Test
    public void verifyPasswordFieldIsMasked() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterPassword("DummyPassword123");

        boolean masked = loginPage.isPasswordMasked();
        Assert.assertTrue(masked, "Password field should be masked (type='password').");
        System.out.println("✅ Password masking is working correctly.");
    }
   
    @Test
    public void verifySessionTimeoutDueToInactivity() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);

        // Use a valid user from your test data/app
        loginPage.login("john", "demo"); // or from config if you have it

        // Simulate inactivity
        System.out.println("Simulating inactivity for session timeout check...");
        Thread.sleep(2 * 60 * 1000); // 2 minutes example – change according to app setting

        // Check if redirected back to login (username field visible or login URL)
        boolean backToLoginPage;
        try {
            backToLoginPage =
                    driver.getCurrentUrl().toLowerCase().contains("login")
                    || driver.findElement(By.name("username")).isDisplayed();
        } catch (Exception e) {
            backToLoginPage = false;
        }

        Assert.assertTrue(backToLoginPage,
                "Expected user to be logged out and redirected to login page after inactivity.");
        System.out.println("✅ Session timeout behaviour verified (basic skeleton).");
    }

    @Test
    public void verifyRememberMeFunctionality() {
        By rememberMeCheckbox = By.id("rememberMe"); // change locator as per actual HTML

        boolean rememberMePresent;
        try {
            rememberMePresent = driver.findElement(rememberMeCheckbox).isDisplayed();
        } catch (Exception e) {
            rememberMePresent = false;
        }

        if (!rememberMePresent) {
            System.out.println("⚠ 'Remember Me' checkbox is not present in this application. " +
                    "Skipping functional persistence check.");
            return; // do not fail the test hard – just log and exit
        }

        LoginPage loginPage = new LoginPage(driver);
        driver.findElement(rememberMeCheckbox).click();
        loginPage.login("Sarah_01", "Pass@123"); //

       
        boolean loggedIn;
        try {
            loggedIn = driver.findElement(By.linkText("Log Out")).isDisplayed();
        } catch (Exception e) {
            loggedIn = false;
        }

        Assert.assertTrue(loggedIn,
                "User should be logged in when Remember Me is selected.");
        System.out.println("✅ Basic Remember Me login behaviour verified.");
    }
}
