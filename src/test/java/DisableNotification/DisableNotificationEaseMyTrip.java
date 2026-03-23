package DisableNotification;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;


// if this website is not proper for option class pls use https://www.yatra.com/flights

public class DisableNotificationEaseMyTrip {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=null;
		
		
		while(true) {
		System.out.println("Enter Browser Name or 0 to Exit");
		Scanner sc = new Scanner(System.in);
		String browser = sc.nextLine();
		
		if(browser.equalsIgnoreCase("0")) {
			System.out.println("Program terminatted");
			System.exit(0);
		}
		else if(!(browser.equalsIgnoreCase("chrome")|| browser.equalsIgnoreCase("firefox"))) {
			System.out.println("Invalid browser name, ");
			continue;
		}
		else if(browser.equalsIgnoreCase("chrome")) {
		
		// To launch application in Chrome browser
		System.setProperty("webdriver.chrome.driver", "D:\\RBA Infotech\\3. Course Contents\\Selenium\\JAR Files\\drivers\\chromedriver.exe");
		
		// code to disable notification
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);//	options

		
		}
		else if(browser.equalsIgnoreCase("firefox")) {
		System.setProperty("webdriver.gecko.driver", "D:\\RBA Infotech\\3. Course Contents\\Eclipse_2020_09\\Selenium Programs\\Drivers\\geckodriver.exe");			
		
		FirefoxOptions options = new FirefoxOptions();
		options.setProfile(new FirefoxProfile());
		options.addPreference("dom.webnotifications.enabled", true);
		driver = new FirefoxDriver();  //options
	
		}
	
		// To maximize the window
		driver.manage().window().maximize();
				
		//To Launch the URL
		driver.get("https://www.easemytrip.com/flights.html");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@placeholder=\"From\" and @id=\"FromSector_show\"]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@placeholder=\"From\" and @id=\"FromSector_show\"]")).sendKeys("c");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder=\"From\" and @id=\"FromSector_show\"]")).sendKeys("h");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder=\"From\" and @id=\"FromSector_show\"]")).sendKeys("e");
		Thread.sleep(2000);
		
//		// to click ok button
//		driver.findElement(By.xpath("/html/body/app-root/app-home/div[1]/app-header/p-dialog[2]/div/div/div[2]/div/form/div[2]/button")).click();
//		Thread.sleep(2000);
//		   
//		driver.findElement(By.xpath("/html/body/app-root/app-home/div[3]/div/app-main-page/div/div/div[1]/div[1]/div[1]/app-jp-input/div/form/div[4]/div/span[3]/label")).click();
//	
		
		}
	
	}

}
