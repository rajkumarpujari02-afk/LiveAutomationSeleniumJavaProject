package AutomationNinja.Register;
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
