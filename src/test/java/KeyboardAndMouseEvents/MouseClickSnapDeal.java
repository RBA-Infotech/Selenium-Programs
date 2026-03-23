package KeyboardAndMouseEvents;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MouseClickSnapDeal {

	WebDriver driver;

	@BeforeMethod
	public void beforeMethod() {

		driver = new ChromeDriver();
		driver.get("https://www.snapdeal.com/");
		driver.manage().window().maximize();

	}

	@Test
	public void f() {

		// explicit wait until Men
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[1]//a[1]//span[2]")));

		WebElement login = driver.findElement(By.xpath("//li[1]//a[1]//span[2]"));

		Actions acts = new Actions(driver);

		acts.moveToElement(login)
			.pause(Duration.ofSeconds(2))
			.moveToElement(driver.findElement(By.xpath("//span[text()='Casual Shoes']")))
			.click()
			.perform();

		// to check Casual Shoes For Men is displayed
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1")));

		// to print Casual Shoes For Men
		String result = driver.findElement(By.xpath("//h1")).getText();
		System.out.println(result);
	}

	@AfterMethod
	public void afterMethod() throws InterruptedException {
		Thread.sleep(3000);
		driver.close();

	}

}
