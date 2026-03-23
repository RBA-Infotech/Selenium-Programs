package BasicPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FacebookWithModularity {
	
	WebDriver driver;
	
	public void setupDriver() {
		driver = DriverSetup.getWebDriver();
	}
	
	public void navigateToURL() {
		driver.get("https://www.facebook.com/");
	}
	
	public void setUserName(String uName) throws InterruptedException {
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys(uName);
		Thread.sleep(2000);
	}
	
	public void setPassword(String pwd) throws InterruptedException {
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys(pwd);
		Thread.sleep(2000);
	}
	
	public void clickLogin() {
		WebElement loginLoc = driver.findElement(By.name("login"));
		loginLoc.click();
	}
	
	public void validateHomePage() {
		String actResult = driver.findElement(By.xpath("//*[text()='Senthil']")).getText();
	
		if(actResult.equals("Senthil"))
			System.out.println("Login Success");
		else
			System.out.println("Login Failure - pls check your username or password");
	
	}
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		FacebookWithModularity fwm = new FacebookWithModularity();
		fwm.setupDriver();
		fwm.navigateToURL();
		fwm.setUserName("9094018902");
		fwm.setPassword("Adsf@13245345");
		fwm.clickLogin();
		fwm.validateHomePage();
		
		fwm.setupDriver();   
		/*
		 *  Advantages of Modularity
		 * 
		 *  1. Code Reusability
		 *  2. More Readabiity
		 *  3. More Maintainability
		 * 
		 * 
		 */
		
	}

}
