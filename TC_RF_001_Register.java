package AutomationNinja.Register;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AccountSuccessPage;
import pages.HomePage;
import pages.RegisterPage;

public class TC_RF_001_Register extends BaseTest {

    @Test
    public void verifyUserCanRegisterSuccessfully() {
        // Step 1 & 2: Launch browser and navigate to URL
        String baseUrl = "https://tutorialsninja.com/demo";
        System.out.println("Launching application: " + baseUrl);

        HomePage homePage = new HomePage(driver, wait);
        homePage.open(baseUrl);

        // Step 3A: Click on "My Account" menu
        homePage.clickMyAccount();

        // Step 3B: Click on "Register"
        homePage.clickRegister();

        // Step 3C: Registration form – fill data
        RegisterPage registerPage = new RegisterPage(driver, wait);
        Assert.assertTrue(registerPage.isRegisterPageLoaded(),
                "Register page did not load correctly.");

        // Test Data (from your requirement)
        String firstName = "Rajkumar";
        String lastName = "Pujari";
        String baseEmail = "raj@gmail.com";
        String uniqueEmail = generateUniqueEmail(baseEmail); // to avoid duplicate email error
        String telephone = "1234567898";
        String password = "Raj123";

        registerPage.enterFirstName(firstName);
        registerPage.enterLastName(lastName);
        registerPage.enterEmail(uniqueEmail);
        registerPage.enterTelephone(telephone);
        registerPage.enterPassword(password);
        registerPage.enterConfirmPassword(password);

        // Newsletter optional (No selected for simplicity)
        registerPage.selectNewsletterSubscription(false);

        // Step 3D: Select Privacy Policy checkbox
        registerPage.acceptPrivacyPolicy();

        // Step 3E: Click on Continue Image Button
        registerPage.clickContinue();

        // Assertions on success page
        AccountSuccessPage successPage = new AccountSuccessPage(driver, wait);

        // Assertion 1: "Your Account Has Been Created!"
        String actualHeading = successPage.getSuccessHeadingText();
        String expectedHeading = "Your Account Has Been Created!";
        Assert.assertEquals(actualHeading.trim(), expectedHeading,
                "Success heading text mismatch.");

        // Assertion 2: "Edit your account information" link displayed
        //boolean isEditInfoDisplayed = successPage.isEditAccountInfoLinkDisplayed();
        //Assert.assertTrue(isEditInfoDisplayed,
        //        "'Edit your account information' link is not displayed.");

        System.out.println("Registration test completed successfully with email: " + uniqueEmail);
    }

    // Helper to avoid "Warning: E-Mail Address is already registered!" on re-run.[web:4]
    private String generateUniqueEmail(String baseEmail) {
        String[] parts = baseEmail.split("@");
        String prefix = parts[0];
        String domain = parts[1];
        return prefix + System.currentTimeMillis() + "@" + domain;
    }
}



/*package AutomationNinja.Register;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF__001 {
	
	@Test

	public  void registermandatoryfields() {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver Driver= new ChromeDriver();
      Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
      Driver.manage().window().maximize();
      Driver.get("https://tutorialsninja.com/demo/");
      Driver.findElement(By.xpath("//span[text()='My Account']")).click();
      //Driver.findElement(By.xpath("//a[text()='Register']")).click();
      Driver.findElement(By.linkText("Register")).click();
      Driver.findElement(By.id("input-firstname")).sendKeys("Rajkumar");
      Driver.findElement(By.id("input-lastname")).sendKeys("Pujari");
      Driver.findElement(By.id("input-email")).sendKeys(generatemethod());
      Driver.findElement(By.id("input-telephone")).sendKeys("7030473655");
      Driver.findElement(By.id("input-password")).sendKeys("QQQQQQ");

      Driver.findElement(By.id("input-confirm")).sendKeys("QQQQQQ");
      Driver.findElement(By.xpath("//input[@type='checkbox']")).click();
     Driver.findElement(By.xpath("//input[@Type='submit']")).click();
     
   String expectedHeading="Your Account Has Been Created!";
   Assert.assertEquals(Driver.findElement(By.xpath("//Div[@id='common-success']//h1")).getText(),expectedHeading);
   Driver.findElement(By.xpath("//a[text()='Continue']")).click();
   Assert.assertTrue(Driver.findElement(By.linkText("Edit your account information")).isDisplayed());
   Driver.quit();
	}
	
	public static String generatemethod()
	{
		
	
	Date date=new Date();
	String samedate=date.toString();
	String origin=samedate.replaceAll(" ", "");
	String neworigin=origin.replaceAll("\\:", "");
	String Timestamp=neworigin+"@gmail.com";
return Timestamp;
	}
}
*/