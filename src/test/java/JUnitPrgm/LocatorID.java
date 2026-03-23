package JUnitPrgm;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;



public class LocatorID {

	static WebDriver driver;
	
	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		System.setProperty("webdriver.chrome.driver", "D:\\RBA Infotech\\3. Course Contents\\Testing Full Stack\\"
				+ "JAR Files\\drivers\\chromedriver.exe");
		
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		driver = new ChromeDriver(option); // new FireFoxDriver();
		
		driver.get("https://www.facebook.com/"); 
		driver.manage().window().maximize();
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
		//driver.close();
	}

	@Test
	public void validateLogin() {
		driver.findElement(By.id("email")).sendKeys("senthil.natarajan1979@gmail.com");
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		driver.findElement(By.name("pass")).sendKeys("Asdf@1234");
		
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(By.name("login")).click();
		
		try {
			Thread.sleep(6000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		String expResult = "Senthil";
		String actResult = driver.findElement(By.xpath("//*[@id=\"mount_0_0_uy\"]/div/div[1]/div/div[2]/div[4]/div[1]/div[4]/a/span/span")).getText();
	
		Assert.assertEquals(actResult, expResult);
		
		Assert.assertTrue(true);
		Assert.assertFalse(false);
	
	}

}
