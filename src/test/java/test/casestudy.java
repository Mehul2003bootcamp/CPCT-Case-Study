package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Library.Reusability;
import utilities.Helper;

public class casestudy {
	public WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=Helper.startBrowser("Chrome", "https://www.google.com/maps/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test
	public void ScrollDemo() throws Exception {
//		driver.get("https://www.google.com/");
//		driver.get("https://www.google.com/maps/");
		driver.findElement(By.id("searchboxinput")).sendKeys("Wankhede Stadium"+ Keys.ENTER);
		
		Reusability.capturedscreenshots(driver,"1. launch application");
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
		
		String abc=driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[2]/div[9]/div[8]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[2]/span[1]/span[1]/button[1]")).getText();
		validate(abc,"Stadium");
		
		String title=driver.getTitle();
		validate(title,"Wankhede Stadium - Google Maps");
		
		String rating = driver.findElement(By.xpath("//span[contains(text(),'4.5')]")).getText();
		String Norating = driver.findElement(By.xpath("//span[@aria-label='39,943 reviews']")).getText();
		System.out.println("Ratings point : "+rating);
		System.out.println("Number of reviews : "+Norating);
		
		WebElement Website = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'mumbaicricket.com')]")));
		String websitecheck = Website.getText();
		if(websitecheck.equals("mumbaicricket.com")) {
			System.out.println("Website Link Verification SUCESS");
		}else {
			System.out.println("Website Link Verification Failed");
		}
				
		String address = driver.findElement(By.xpath("//div[contains(@class,'Io6YTe fontBodyMedium kR99db fdkmkc')][normalize-space()='Netaji Subhash Chandra Bose Rd, Churchgate, Mumbai, Maharashtra 400020']")).getText();
		System.out.println("Address is : "+address);
		
		WebElement Phoneno = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("DkEaL")));
		String phoneNo = Phoneno.getText();
		if(phoneNo.equals("022 2279 5500")) {
			System.out.println("Sucess: Phone number Found");
		}else {
			System.out.println("Failed: Phone number Not Found");
		}
		
		Reusability.capturedscreenshots(driver, "Test execution instant");
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	private void validate(String actual,String expected) {
		if(actual.equals(expected)) {
			System.out.println("Test Succesful");
		}
		else {
			System.out.println("Test Failed");
		}
	}
}
