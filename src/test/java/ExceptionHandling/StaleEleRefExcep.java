package ExceptionHandling;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StaleEleRefExcep {

	static WebDriver driver;
	static WebDriverWait wait;
	
	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		performSearch("what is genAI");
		performSearch("what is prompt engineering");
	}
	
	static void performSearch(String searchMsg) throws InterruptedException {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("textarea[name='q']")));
		
		driver.findElement(By.name("q")).sendKeys(searchMsg);
		driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		driver.navigate().refresh();
		driver.findElement(By.name("q")).clear();
		Thread.sleep(1000);
	}
}
