package JUnitPrgm;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorClass {

	static WebDriver driver;

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"D:\\RBA Infotech\\3. Course Contents\\Testing Full Stack\\" + "JAR Files\\drivers\\chromedriver.exe");

		driver = new ChromeDriver(); // new FireFoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.mycontactform.com/");

	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	//	driver.close();
	}

	@Test
	public void test() {
		driver.findElement(By.id("user")).sendKeys("sen1");
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(By.name("pass")).sendKeys("Asdf@1234");
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// to locate the elements via classname
		driver.findElement(By.className("btn_log")).click();
	}

}
