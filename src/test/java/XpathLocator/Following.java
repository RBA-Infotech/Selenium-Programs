package XpathLocator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Following {

	WebDriver driver;

	@BeforeMethod
	public void beforeMethod() {
		driver = new ChromeDriver();
		driver.get("https://money.rediff.com/gainers");
		driver.manage().window().maximize();
	}

	@Test
	public void testGetRating() throws InterruptedException {

		List<WebElement> totalCompanies = driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr/td[1]"));

		System.out.println("Total no of Companies: " + totalCompanies.size());
		
		for (WebElement webElement : totalCompanies) {
			if(webElement.getText().equals("KK Shah Hospitals")) {
				String currentPrice = driver.findElement(By.xpath("//a[contains(text(), 'KK ')]/following::td[3]")).getText();
				System.out.println("Current Price of KK Shah: " + currentPrice);
			}
		}
		
	}

	@AfterMethod
	public void afterMethod() throws InterruptedException {
		Thread.sleep(6000);
		driver.close();
	}

}
