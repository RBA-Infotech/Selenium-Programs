package wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FluentWaitBookswager {

	WebDriver driver;

	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.bookswagon.com/");
	}

	@Test(dataProvider = "getTestData")
	public void testDataProvider(String bookName, String sortBy, int nthBook) {

		Wait<WebDriver> wait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(StaleElementReferenceException.class);

		WebElement search = wait.until(driver -> driver.findElement(By.id("inputbar")));

		search.clear();
		search.sendKeys(bookName);
		search.sendKeys(Keys.ENTER);

//Wait for sort dropdown
		WebElement sortDropdown = wait.until(driver -> driver.findElement(By.id("ddlSort")));

		Select sort = new Select(sortDropdown);
		sort.selectByVisibleText(sortBy);

//Wait for nth book safely
		WebElement book = wait
				.until(driver -> driver.findElement(By.xpath("(//div[@class='title'])[" + nthBook + "]/a")));

		System.out.println(book.getText());

	}

	@DataProvider
	public Object[][] getTestData() {
		Object[][] data = new Object[][] { 
			{ "Selenium", "Price - Low to High", 3 },
			{ "Java", "Price - High to Low", 2 }
			};
		
		return data;
	}

	@AfterClass
	public void tearDown() {
		//driver.quit();
	}
}
