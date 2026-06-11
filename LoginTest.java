/**
 * ALTERNATIVE LoginTest.java - Works Even If HomePage Has Issues
 * 
 * This version creates LoginPage directly without HomePage navigation
 * Use this if you're still having HomePage constructor issues
 * 
 * Location: /LiveAutomationProject/src/test/java/tests/LoginTest.java
 */

package AutomationNinja.Register;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MyAccountPage;

/**
 * Test class for Login functionality
 * Direct navigation version - doesn't require HomePage updates
 */
public class LoginTest extends BaseTest {

    private static final String BASE_URL = "https://tutorialsninja.com/demo/";
    private static final String LOGIN_URL = "https://tutorialsninja.com/demo/index.php?route=account/login";

    /**
     * Test successful login with valid credentials
     */
    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        try {
            // Direct navigation to login page
            driver.get(LOGIN_URL);

            LoginPage loginPage = new LoginPage(driver);
            MyAccountPage myAccountPage = new MyAccountPage(driver);

            // UPDATE: Replace with actual valid credentials
            loginPage.performLogin("testuser@example.com", "Test@123");

            Assert.assertTrue(myAccountPage.isMyAccountPageDisplayed(), 
                "User should be redirected to My Account page after successful login");

            Assert.assertEquals(loginPage.getPageTitle(), "My Account", 
                "Page title should be 'My Account'");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    /**
     * Test login with invalid email
     */
    @Test(priority = 2, description = "Verify login fails with invalid email")
    public void testLoginWithInvalidEmail() {
        try {
            driver.get(LOGIN_URL);

            LoginPage loginPage = new LoginPage(driver);

            loginPage.performLogin("invalid@example.com", "Password123");

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for invalid credentials");

            String errorText = loginPage.getErrorMessage();
            Assert.assertTrue(errorText.contains("Warning") || errorText.contains("No match"), 
                "Error message should indicate login failure");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    /**
     * Test login with invalid password
     */
    @Test(priority = 3, description = "Verify login fails with invalid password")
    public void testLoginWithInvalidPassword() {
        try {
            driver.get(LOGIN_URL);

            LoginPage loginPage = new LoginPage(driver);

            loginPage.performLogin("testuser@example.com", "WrongPassword");

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for invalid password");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    /**
     * Test login with empty email field
     */
    @Test(priority = 4, description = "Verify login fails with empty email")
    public void testLoginWithEmptyEmail() {
        try {
            driver.get(LOGIN_URL);

            LoginPage loginPage = new LoginPage(driver);

            loginPage.performLogin("", "Password123");

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed when email is empty");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    /**
     * Test login with empty password field
     */
    @Test(priority = 5, description = "Verify login fails with empty password")
    public void testLoginWithEmptyPassword() {
        try {
            driver.get(LOGIN_URL);

            LoginPage loginPage = new LoginPage(driver);

            loginPage.performLogin("testuser@example.com", "");

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed when password is empty");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    /**
     * Test login with both fields empty
     */
    @Test(priority = 6, description = "Verify login fails with empty credentials")
    public void testLoginWithEmptyCredentials() {
        try {
            driver.get(LOGIN_URL);

            LoginPage loginPage = new LoginPage(driver);

            loginPage.performLogin("", "");

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed when both fields are empty");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    /**
     * Test navigation to register page from login page
     */
    @Test(priority = 7, description = "Verify user can navigate to register page from login page")
    public void testNavigationToRegisterPage() {
        try {
            driver.get(LOGIN_URL);

            LoginPage loginPage = new LoginPage(driver);

            loginPage.clickRegisterLink();

            Assert.assertEquals(loginPage.getPageTitle(), "Register Account", 
                "User should be redirected to Register Account page");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    /**
     * Test logout functionality after successful login
     */
    @Test(priority = 8, description = "Verify user can logout after successful login")
    public void testLogoutFunctionality() {
        try {
            driver.get(LOGIN_URL);

            LoginPage loginPage = new LoginPage(driver);
            MyAccountPage myAccountPage = new MyAccountPage(driver);

            // UPDATE: Replace with actual valid credentials
            loginPage.performLogin("testuser@example.com", "Test@123");

            Assert.assertTrue(myAccountPage.isMyAccountPageDisplayed(), 
                "User should be logged in");

            myAccountPage.clickLogout();

            Assert.assertTrue(loginPage.getPageTitle().contains("Logout") || 
                            loginPage.getPageTitle().contains("Account"), 
                "User should be redirected to logout confirmation page");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
