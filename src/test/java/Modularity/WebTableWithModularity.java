package Modularity;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

class DynamicWebTable {

	WebDriver driver;

	public void setUpDriver() {

		String userDir = System.getProperty("user.dir");

		System.setProperty("webdriver.chrome.driver", userDir + "\\Drivers\\chromedriver.exe");
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		driver = new ChromeDriver(option);

		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	}
	
	public void navigateToURL() {
		driver.get("https://www.oyorooms.com/");
	}

	public void setLocation(String location) {
		// Select Location
		driver.findElement(By.xpath("//*[@id=\"autoComplete__home\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"autoComplete__home\"]")).sendKeys(location);
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(By.xpath("//*[@id=\"autoComplete__home\"]")).sendKeys(Keys.ARROW_DOWN);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(By.xpath("//*[@id=\"autoComplete__home\"]")).sendKeys(Keys.ENTER);
	}

	public void setDate() {
		// select date
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/div[1]/div[3]/div/div[1]/div/div[2]/div/div/span[1]"))
				.click();
		driver.findElement(By.xpath(
				"//*[@id=\"root\"]/div/div[3]/div[1]/div[3]/div/div[1]/div/div[2]/div/span/div/div/div[2]/table/tbody/tr[5]/td[4]/span"))
				.click();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(By.xpath(
				"//*[@id=\"root\"]/div/div[3]/div[1]/div[3]/div/div[1]/div/div[2]/div/span/div/div/div[2]/table/tbody/tr[5]/td[5]/span"))
				.click();
	}

	public void clickSearchButton() {
		// Click Search Button
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/div[1]/div[3]/div/div[1]/div/div[4]/button")).click();
	}

	// This method will display top 5 hotels from the search result
	public void getHotelDetails() {
		String hotelName;
		String hotelPrice;

		System.out.println("Hotel Name  - Hotel Price");

		for (int i = 1; i <= 9; i = i + 2) {
			hotelName = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/div/div/div[3]/section/div/div[2]/div[" + i + "]/div/div[2]/div/div[1]/div[2]/div[1]/a/h3")).getText();
			hotelPrice = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/div/div/div[3]/section/div/div[2]/div[" + i 
					+ "]/div/div[2]/div/div[2]/div[2]/div[1]/div/div[1]/span[1]")).getText();
			System.out.println(hotelName + " - " + hotelPrice);
		}

	}
}
	
	public class WebTableWithModularity{

		public static void main(String[] args) {
		// TODO Auto-generated method stub

		DynamicWebTable dynamicWebTable = new DynamicWebTable();
		dynamicWebTable.setUpDriver();
		dynamicWebTable.navigateToURL();
		dynamicWebTable.setLocation("Chennai");
		wait(2000);
		dynamicWebTable.setDate();
		wait(2000);
		dynamicWebTable.clickSearchButton();
		wait(3000);
		dynamicWebTable.getHotelDetails();
		
		
		/*****************
		 * 
		 * 3 advantages of Modularity
		 * Reusability
		 * Readablity
		 * Maintability
		 * 
		 ********************/
	}

	public static void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
