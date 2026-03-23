package JUnitPrgm;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

class SelectDropDown1 {

	static WebDriver driver;
	
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"D:\\RBA Infotech\\3. Course Contents\\Testing Full Stack\\" + "JAR Files\\drivers\\chromedriver.exe");

		driver = new ChromeDriver(); // new FireFoxDriver();
		driver.manage().window().maximize();
		driver.get("https://en-gb.facebook.com/");
	
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	//	driver.quit();
	}

	@Test
	void test() {

		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[5]/a")).click();
		
/************************************
 * 
 * 
 * 1. selectByIndex()
 * 2. selectByValue()
 * 3. selectByVisibleText()
 */
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Select s1 = new Select(driver.findElement(By.id("day")));
		s1.selectByIndex(3);
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Select s2 = new Select(driver.findElement(By.id("month")));
		s2.selectByVisibleText("Nov");
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Select s3 = new Select(driver.findElement(By.id("year")));
		s3.selectByValue("2017");
		
	}

}
