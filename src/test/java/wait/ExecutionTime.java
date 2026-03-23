package wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExecutionTime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(); // edge browser is opened

		driver.manage().window().maximize();

		driver.get("https://www.flipkart.com/");

		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[2]/div/form/div[1]/input")).sendKeys("9094018902");
		wait(1000);
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[2]/div/form/div[2]/input")).sendKeys("Adsf@1324");
		wait(1000);
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[2]/div/form/div[4]/button")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		long startTime, endTime;
	
//		startTime = System.nanoTime();
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Senthil']")));
//		endTime = System.nanoTime();
//
//		System.out.println("Start Time: " + startTime + "\nEndTime: " + endTime
//				+ "\nTime taken to search from All Elements: " + (endTime - startTime));

		startTime = System.nanoTime();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/div[1]/div[1]/div[2]/div[3]/div/div/div/div")));
		endTime = System.nanoTime();

		System.out.println("Start Time: " + startTime + "\nEndTime: " + endTime
				+ "\nTime taken to search for Absolute Xpath: " + (endTime - startTime));

		boolean result = driver.findElement(By.xpath("//*[text()='Senthil']")).isDisplayed();

		if (result)
			System.out.println("Flipkart login successful");
		else
			System.out.println("Flipkart login Failure");

	}

	static void wait(int msec) {

		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
