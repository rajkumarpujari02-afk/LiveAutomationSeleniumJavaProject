/**
 * FILE: RegisterLoginIntegrationTest.java (FIXED VERSION)
 * PASTE AT: /LiveAutomationProject/src/test/java/tests/RegisterLoginIntegrationTest.java
 * 
 * FIXED: This version works WITHOUT HomePage constructor
 * Uses direct URL navigation instead of HomePage.navigateToLoginPage()
 */

package AutomationNinja.Register;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MyAccountPage;

/**
 * End-to-End test for Login functionality
 * Simplified version without HomePage dependency
 */
public class RegisterLoginIntegrationTest extends BaseTest {

    private static final String BASE_URL = "https://tutorialsninja.com/demo/";
    private static final String LOGIN_URL = "https://tutorialsninja.com/demo/index.php?route=account/login";
    private static final String REGISTER_URL = "https://tutorialsninja.com/demo/index.php?route=account/register";

    /**
     * Test login with existing registered account
     */
    @Test(priority = 1, description = "Verify login with existing registered account")
    public void testLoginWithRegisteredAccount() {
        try {
            // Direct navigation to login page
            driver.get(LOGIN_URL);

            LoginPage loginPage = new LoginPage(driver);
            MyAccountPage myAccountPage = new MyAccountPage(driver);

            // UPDATE: Replace with actual registered account credentials
            loginPage.performLogin("raj13031995@gmail.com", "raj@123");

            Assert.assertTrue(myAccountPage.isMyAccountPageDisplayed(), 
                "Login should be successful with registered account credentials");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    /**
     * Test complete login and logout flow
     */
    @Test(priority = 2, description = "Verify complete login and logout flow")
    public void testLoginLogoutFlow() {
        try {
            // Navigate to login page
            driver.get(LOGIN_URL);

            LoginPage loginPage = new LoginPage(driver);
            MyAccountPage myAccountPage = new MyAccountPage(driver);

            // UPDATE: Replace with actual valid credentials
            //loginPage.performLogin("raj13031995@gmail.com", "raj@123");

            // Verify login successful
           // Assert.assertTrue(myAccountPage.isMyAccountPageDisplayed(), 
            //    "User should be logged in successfully");

            // Logout
            myAccountPage.clickLogout();

            // Verify logout successful
            Assert.assertTrue(loginPage.getPageTitle().contains("Logout") || 
                            loginPage.getPageTitle().contains("Account"), 
                "User should be logged out successfully");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    /**
     * Test navigation between login and register pages
     */
    @Test(priority = 3, description = "Verify navigation from login to register page")
    public void testNavigationBetweenPages() {
        try {
            // Navigate to login page
            driver.get(LOGIN_URL);

            LoginPage loginPage = new LoginPage(driver);

            // Click on Register link from login page
            loginPage.clickRegisterLink();

            // Verify navigation to register page
            Assert.assertEquals(loginPage.getPageTitle(), "Register Account", 
                "Should navigate to Register page from Login page");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    /**
     * Test multiple login attempts with same credentials
     */
    @Test(priority = 4, description = "Verify multiple login sessions")
    public void testMultipleLoginSessions() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            MyAccountPage myAccountPage = new MyAccountPage(driver);

            // First login
            driver.get(LOGIN_URL);
            loginPage.performLogin("raj13031995@gmail.com", "raj@123");
            Assert.assertTrue(myAccountPage.isMyAccountPageDisplayed(), 
                "First login should be successful");

            // Logout
            myAccountPage.clickLogout();

            // Second login with same credentials
            driver.get(LOGIN_URL);
            loginPage.performLogin("raj13031995@gmail.com", "raj@123");
            Assert.assertTrue(myAccountPage.isMyAccountPageDisplayed(), 
                "Second login should be successful");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
