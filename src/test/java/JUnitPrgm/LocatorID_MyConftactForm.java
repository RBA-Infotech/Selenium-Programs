package JUnitPrgm;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

class LocatorID_MyConftactForm {

	static WebDriver driver;
	
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"D:\\RBA Infotech\\3. Course Contents\\Testing Full Stack\\JAR Files\\drivers\\chromedriver.exe");

		driver = new ChromeDriver(); // new FirefoxDriver(), new IEDriver()
		driver.manage().window().maximize();
		driver.get("https://www.mycontactform.com/index.php");
			
	}

	
	
	@AfterAll
	static void tearDownAfterClass() throws Exception {
		driver.quit();
	}

	@Test
	void validateLogin() {
		
		driver.findElement(By.id("user")).sendKeys("sen1");
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(By.id("pass")).sendKeys("Asdf@1234");
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(By.name("btnSubmit")).click();
		
		String actResult = driver.findElement(By.xpath("//*[@id=\"user_bar\"]/h5")).getText();
		
		Assert.assertEquals(actResult, "Welcome sen1");
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}





