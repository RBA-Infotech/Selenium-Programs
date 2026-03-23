package ChallengingPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


/****************************************
 * 
 * Here the challenge is getting phone no from car washing services from the list
 * @author senth
 *
 ***************************************/

public class CarWashServices {

	WebDriver driver;

	void setupDriver() {
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.justdial.com/");
	}

	void searchForServices(String serviceName) throws InterruptedException {
		driver.findElement(By.id("srchbx")).sendKeys(serviceName);
		Thread.sleep(2000);
		driver.findElement(By.id("srchbx")).sendKeys(Keys.ENTER);
		Thread.sleep(4000);
	}
	
	void getPhoneNo() {
		String phoneNo = driver.findElement(By.xpath("//*[@id=\"bcard0\"]/div[1]/section/div[1]/p[2]/span/a/b")).getText();
		System.out.println("Phone No: " + phoneNo + "***");
	}
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		CarWashServices cws = new CarWashServices();

		cws.setupDriver();
		cws.searchForServices("Car Washing Services");
		cws.getPhoneNo();
		

	}

}
