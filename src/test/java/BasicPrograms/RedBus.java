package BasicPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBus {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.redbus.com/"); // https://www.flipkart.com/  https://www.redbus.com/
		driver.manage().window().maximize();

		String expResult = "Book Bus Tickets Online with redBus!";

		String actResult = driver.getTitle();

		if (actResult.equals(expResult)) {
			System.out.println("Passed");
		} else
			System.out.println("Failed");

		Thread.sleep(4000);
		driver.quit();
	}

}
