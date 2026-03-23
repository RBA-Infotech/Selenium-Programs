package JUnitPrgm;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

class RedBus {

	static WebDriver driver;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"D:\\RBA Infotech\\3. Course Contents\\Testing Full Stack\\JAR Files\\drivers\\chromedriver.exe");

		driver = new ChromeDriver(); // new FirefoxDriver(), new IEDriver()
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/"); // https://www.redbus.in/ https://www.facebook.com/

	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		driver.quit();
	}

	@Test
	void validateRedBusWebsite() {

		String expResult = "book Bus Travels, AC Volvo Bus, rPool & Bus Hire - redBus India";

		String actResult = driver.getTitle();

		Assert.assertEquals(actResult, expResult);
	}

}
