package KeyboardAndMouseEvents;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardEventCopyPasteToolsQA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		WebDriver driver;
		System.setProperty("webdriver.chrome.driver", "Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/text-box");

		// Enter full name
		WebElement fullName = driver.findElement(By.id("userName"));
		fullName.sendKeys("Selenium Training");

		// Enter the Email
		WebElement email = driver.findElement(By.id("userEmail"));
		email.sendKeys("sen@gmail.com");

		// Enter the Current Address
		WebElement currentAddress = driver.findElement(By.id("currentAddress"));
		currentAddress.sendKeys("11th street");

		// To select all text in the Current Address
//        currentAddress.sendKeys(Keys.CONTROL);  // ctrl + a
//        currentAddress.sendKeys("a");
//        wait(2000);
//        
//        // to copy the selected text
//        currentAddress.sendKeys(Keys.CONTROL);
//        currentAddress.sendKeys("c");
//        
//        //Press the TAB Key to Switch Focus to Permanent Address
//        currentAddress.sendKeys(Keys.TAB);
//        wait(2000);
//        
//        //Paste the Address in the Permanent Address field
//        WebElement permanentAddress=driver.findElement(By.id("permanentAddress"));
//        permanentAddress.sendKeys(Keys.CONTROL);
//        permanentAddress.sendKeys("v");
        
		
		// below code works with helps of Actions class
		  Actions acts = new Actions(driver); 
		  acts.keyDown(Keys.CONTROL);
		  acts.sendKeys("a"); 
		  acts.keyUp(Keys.CONTROL);
		  acts.build().perform(); 
		  wait(2000);
		  
		  // actions.sendKeys(Keys.ARROW_RIGHT);
		  
		  // Copy the Current Address using CTRL + C 
		  acts.keyDown(Keys.CONTROL);
		  acts.sendKeys("c"); 
		  acts.keyUp(Keys.CONTROL);
		  acts.build().perform(); 
		  wait(2000);
		  
		  // Press the TAB Key to Switch Focus to Permanent Address
		  acts.sendKeys(Keys.TAB); 
		  acts.build().perform(); 
		  wait(2000);
		  
		  // Paste the Address in the Permanent Address field using CTRL + V
		  acts.keyDown(Keys.CONTROL); 
		  acts.sendKeys("v");
		  acts.keyUp(Keys.CONTROL); 
		  acts.build().perform();
		 	}

	public static void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
