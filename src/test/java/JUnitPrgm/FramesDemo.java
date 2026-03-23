package JUnitPrgm;



import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesDemo  {

	static WebDriver driver;

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"D:\\RBA Infotech\\3. Course Contents\\Testing Full Stack\\" + "JAR Files\\drivers\\chromedriver.exe");

		driver = new ChromeDriver(); // new FireFoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://docs.oracle.com/javase/7/docs/api/");
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	//	driver.close();
	}

	@Test
	public void testLoginIntoFlipkart() {

		/************
		 * 3 ways to locate a iFrame
		 * By Index
		 * By Name or ID
		 * By WebElement
		 * 
		 */
		
		System.out.println("Currently Focused Frame: " + driver.findElement(By.tagName("frame")).getAttribute("src"));
		
		//driver.switchTo().frame(2);
		driver.switchTo().frame("classFrame");
		
		System.out.println("Msg in Overview Frame: " + driver.findElement(By.xpath("/html/body/div[3]/h1")).getText());
	}

}
