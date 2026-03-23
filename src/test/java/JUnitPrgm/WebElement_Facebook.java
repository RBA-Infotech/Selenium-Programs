package JUnitPrgm;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

class WebElement_Facebook {

	static WebDriver driver;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"D:\\RBA Infotech\\3. Course Contents\\Testing Full Stack\\" + "JAR Files\\drivers\\chromedriver.exe");

		driver = new ChromeDriver(); // new FireFoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		// driver.quit();
	}

	

	@Test
	void test() {

		driver.findElement(By.id("email")).sendKeys("9094018902");
		
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("9094018902");
		
		username.sendKeys("86857586");

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		driver.findElement(By.name("pass")).sendKeys("Asdf@1234");
		
//		WebElement password = driver.findElement(By.name("pass"));
//		password.sendKeys("Asdf@1234");

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		driver.findElement(By.name("login")).click(); //

		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		String actResult = driver.findElement(By.xpath(
				"/html/body/div[1]/div/div[1]/div/div[3]/div/div/div[1]/div[1]/div/div[3]/div/div/div[1]/div/div[1]/div/div/div[2]/div/div[1]/a/div[1]/div[2]/div/div/div/div/span"))
				.getText();

		Assert.assertEquals("RBA Infotech", actResult);

	}

}
