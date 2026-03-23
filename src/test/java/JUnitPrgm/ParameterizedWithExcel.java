package JUnitPrgm;

import java.time.Duration;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParameterizedWithExcel {

	static WebDriver driver;
	
	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"D:\\RBA Infotech\\3. Course Contents\\Testing Full Stack\\" + "JAR Files\\drivers\\chromedriver.exe");

		driver = new ChromeDriver(); // new FireFoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.easemytrip.com/flights.html");
	
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	}

	@Test
	public void test() {

		String file = ".\\TestData\\InputDataEaseMyTrip.xlsx";
		
		String[] data = new String[2];
		
		for(int rowNo = 0; rowNo < 2; rowNo++) {
		
			data = ReadExcelEaseMyTrip.readData(file, rowNo);
			
		// from locaiton
		driver.findElement(By.id("FromSector_show")).click();
		driver.findElement(By.id("FromSector_show")).sendKeys(data[0]);
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		driver.findElement(By.id("FromSector_show")).sendKeys(Keys.ARROW_DOWN);
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		driver.findElement(By.id("FromSector_show")).sendKeys(Keys.ENTER);
		
		// to location
		//driver.findElement(By.id("Editbox13_show")).click();
		driver.findElement(By.id("Editbox13_show")).sendKeys(data[1]);
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		driver.findElement(By.id("Editbox13_show")).sendKeys(Keys.ARROW_DOWN);
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		driver.findElement(By.id("Editbox13_show")).sendKeys(Keys.ENTER);
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		// Select the data - 25/05/2022
		driver.findElement(By.id("snd_0_03/07/2022")).click();
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		// click on search button
		driver.findElement(By.xpath("//*[@id=\"search\"]/input")).click();
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		System.out.print(driver.findElement(By.xpath("//*[@id=\"ResultDiv\"]/div/div/div[4]/div[1]/div[1]/div[1]/div[1]/div/div[2]/span[1]")).getText() + "\t");
		System.out.println(driver.findElement(By.xpath("//*[@id=\"spnPrice1\"]")).getText());
		
		driver.navigate().back();
		}
		
	}

}
