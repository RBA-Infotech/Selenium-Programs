package Modularity;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebTableWithoutModularity {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		String userDir = System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver", userDir + "\\Drivers\\chromedriver.exe");

		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(option);

		driver.manage().window().maximize();

		driver.get("https://www.oyorooms.com/");

		// Select Location
		driver.findElement(By.xpath("//*[@id=\"autoComplete__home\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"autoComplete__home\"]")).sendKeys("Chennai");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"autoComplete__home\"]")).sendKeys(Keys.ARROW_DOWN);

		// driver.findElement(By.xpath("//*[@id=\"autoComplete__home\"]")).sendKeys(keys.);

		Thread.sleep(1000);// *[@id=\"autoComplete__home\"]")).sendKeys
		driver.findElement(By.xpath("//*[@id=\"autoComplete__home\"]")).sendKeys(Keys.ENTER);

		// select date
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/div[1]/div[3]/div/div[1]/div/div[2]/div/div/span[1]"))
				.click();

		// select check-in date
		driver.findElement(By.xpath(
				"//*[@id=\"root\"]/div/div[3]/div[1]/div[3]/div/div[1]/div/div[2]/div/span/div/div/div[2]/table/tbody/tr[5]/td[4]/span"))
				.click();
		Thread.sleep(1000);

		// select check-out date
		driver.findElement(By.xpath(
				"//*[@id=\"root\"]/div/div[3]/div[1]/div[3]/div/div[1]/div/div[2]/div/span/div/div/div[2]/table/tbody/tr[5]/td[5]/span"))
				.click();

		// Click Search Button
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/div[1]/div[3]/div/div[1]/div/div[4]/button")).click();

		// display hotel details
		String hotelName;
		String hotelPrice;

		System.out.println("Hotel Name  - Hotel Price");

		for (int i = 1; i <= 9; i = i + 2) {
			// to get the Hotel name
			hotelName = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/div/div/div[3]/section/div/div[2]"
					+ "/div[" + i + "]/div/div[2]/div/div[1]/div[2]/div[1]/a/h3")).getText();

			// to get hotel price
			hotelPrice = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/div/div/div[3]/section/div/div[2]"
					+ "/div[" + i + "]/div/div[2]/div/div[2]/div[2]/div[1]/div/div[1]/span[1]")).getText();
			System.out.println(hotelName + " - " + hotelPrice);
		}

	}

}
