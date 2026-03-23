package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

@Test
public class LocatorsIDAndName {

	public void validateRedbusWebsite() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.rediff.com/"); 

		//clicking on sign in anchor link
		driver.findElement(By.linkText("Sign in")).click();
		
		// entering username, password anc login button
		driver.findElement(By.id("login1")).sendKeys("senthil.natarajan1979");
		driver.findElement(By.name("passwd")).sendKeys("Test@1234");
		driver.findElement(By.className("signin-btn")).click();
		
		
		String actResult = driver.findElement(By.className("sub-head-label-bold")).getText();
		Assert.assertTrue(actResult.contains("Please verify SDET"));
		
		Thread.sleep(4000);
		driver.quit();
		
		
		
	}

}
