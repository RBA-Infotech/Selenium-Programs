package JUnitPrgm;

import java.time.Duration;
import java.util.Set;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindow {

	static WebDriver driver;

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"D:\\RBA Infotech\\3. Course Contents\\Testing Full Stack\\" + "JAR Files\\drivers\\chromedriver.exe");

		driver = new ChromeDriver(); // new FireFoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://cookbook.seleniumacademy.com/Config.html");
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
//		driver.close();
	}

	@Test
	public void testSelectFromDropDown() throws InterruptedException {

		String parentWindow = driver.getWindowHandle(); // unique string of parent window

		System.out.println("Patent Window Unique String: " + parentWindow);

		Thread.sleep(2000);

		driver.findElement(By.id("helpbutton")).click();
		Thread.sleep(2000);

		Set<String> allWindows = driver.getWindowHandles(); // unique string parent and child window

		System.out.println("No of widnows: " + allWindows.size());

		for (String obj : allWindows) { // obj = p1, c1
			if (!obj.equals(parentWindow)) { // it is true only for child window
				System.out.println("Title of Child Window is: " + driver.switchTo().window(obj).getTitle());
				System.out.println(
						"Element in Child Window is: " + driver.findElement(By.xpath("/html/body/div/h3")).getText());
			}
		}

//		System.out.println("Title: "+ driver.getTitle());
//		
//		System.out.println(driver.findElement(By.xpath("/html/body/div/h3")).getText());

//	    driver.findElement(By.id("chatbutton")).click();
//	    Thread.sleep(2000);
//	    driver.findElement(By.id("visitbutton")).click();
//	    Thread.sleep(2000);

//	    Set<String> allWidnows = driver.getWindowHandles();

	}

}
