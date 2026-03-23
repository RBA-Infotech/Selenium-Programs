package KeyboardAndMouseEvents;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class KeyboardActivitiesWith {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub


		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/text-box");
		
		//Thread.sleep(3000);
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,300)");
		Thread.sleep(2000);
		
		Actions acts = new Actions(driver);
		
		driver.findElement(By.xpath("//*[@id='currentAddress']")).sendKeys("11th Street");
		Thread.sleep(2000);
		
		//to select all text
		acts.keyDown(Keys.CONTROL);  
		acts.sendKeys("a");
		acts.keyUp(Keys.CONTROL);
		acts.build().perform();
		Thread.sleep(1000);
		
		//t copy all text
		acts.keyDown(Keys.CONTROL); 
		acts.sendKeys("c");
		acts.keyUp(Keys.CONTROL);
		acts.build().perform();
		Thread.sleep(1000);
		
		
		acts.sendKeys(Keys.TAB);
		//acts.build().perform();
		Thread.sleep(2000);
		
		//to paste the text 
		//acts.sendKeys("Keyboard actons");
		
		acts.keyDown(Keys.CONTROL);
		acts.sendKeys("v");
		acts.build().perform();
		acts.keyUp(Keys.CONTROL);
		
	}

}
