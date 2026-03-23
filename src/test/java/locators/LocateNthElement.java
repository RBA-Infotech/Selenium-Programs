package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LocateNthElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/flights.html");
		
		driver.findElement(By.id("FromSector_show")).click();
		wait(2000);
		
		//selecting Bangalore
		WebElement fromcity = driver.findElement(By.xpath("(//*[@id=\"spn12\"])[1]"));
		fromcity.click(); // Chennai(MAA)
		wait(2000);
		
		/***************
		 * another way to locate n-th element is 
		 * 
		 * driver.findElements(By.id("spn12")).get(0).click();
		 */
		
		driver.findElement(By.id("Editbox13_show")).click();
		wait(4000);
		
		// selecting Delhi
		WebElement toCity = driver.findElement(By.xpath("(//*[@id=\"spn2\"])[2]"));
		toCity.click();
		wait(2000);

		// selecting date
		driver.findElement(By.id("ddate")).click();
		wait(2000);
		driver.findElement(By.id("13/09/2022")).click();
		wait(2000);
		
		//clicking on search button
		driver.findElement(By.className("srchBtnSe")).click();
		
	}
	
	static void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
