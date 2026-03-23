package ChallengingPrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AllFlightFares {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver",
				".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		
		driver.findElement(By.xpath("//a[contains(text(),'Flights')]")).click();
		
		driver.findElement(By.id("FromSector_show")).click();
		
		WebElement fromcity = driver.findElement(By.xpath("//*[@id=\"fromautoFill\"]/div[2]/div/ul/li[7]"));
		fromcity.click(); // Chennai(MAA)
		Thread.sleep(3000);
		
		driver.findElement(By.id("Editbox13_show")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[@id=\"toautoFill\"]/div/div/ul/li[9]")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[@id=\"search\"]/input")).click(); //
		
		
		
		

		List<WebElement> listOfFlights = driver
				.findElements(By.xpath("/html/body/form/div[9]/div/div[3]/div/div[2]/div[3]/div"));
		System.out.println("Total No of Flights: " + listOfFlights.size());

		for (int i = 0; i < listOfFlights.size(); i++) {
			// System.out.println(i+" - " +
			// driver.findElement(By.xpath("/html/body/form/div[9]/div/div[3]/div/div[2]/div[3]/div["+i+"]/div/div[1]/div[1]/div[2]/div/div[2]/span[2]")).getText());
			System.out.println(driver
					.findElement(By.xpath("//*[@id=\"divInt" + i + "\"]/div/div[1]/div[1]/div[2]/div/div[2]/span[2]"))
					.getText());
		}

		// all flights - /html/body/form/div[9]/div/div[3]/div/div[2]/div[3]/div
		// first flight -
		// /html/body/form/div[9]/div/div[3]/div/div[2]/div[3]/div[1]/div/div[1]/div[1]/div[2]/div/div[2]/span[2]
		// second flight
		// -/html/body/form/div[9]/div/div[3]/div/div[2]/div[3]/div[2]/div/div[1]/div[1]/div[2]/div/div[2]/span[2]
		//
		// first - //*[@id="divInt0"]/div/div[1]/div[1]/div[2]/div/div[2]/span[2]
		// second - //*[@id="divInt1"]/div/div[1]/div[1]/div[2]/div/div[2]/span[2]
		//
		// String rate =
		// driver.findElement(By.xpath("//*[@id=\"divInt"+i+"\"]/div/div[1]/div[1]/div[2]/div/div[2]/span[2]")).getText();

	}

}
