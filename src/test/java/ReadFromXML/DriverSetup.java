package ReadFromXML;

import java.util.Scanner;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

public class DriverSetup  {

private static WebDriver driver;

public static WebDriver getDriver(String userDir) throws InterruptedException 
{
	// TODO Auto-generated method stub
 
	driver=null;
	
	while(true) {
//		System.out.println("Enter Browser Name or 0 to Exit");
//		Scanner sc = new Scanner(System.in);
		String browser = "chrome"; // sc.nextLine();
		
		
		if(browser.equalsIgnoreCase("0")) {
			System.out.println("Program terminatted");
			System.exit(0);
			}
		else if(!(browser.equalsIgnoreCase("chrome")|| browser.equalsIgnoreCase("firefox")||browser.equalsIgnoreCase("edge"))) {
			System.out.println("Invalid browser name, ");
			continue;
			}
		else if(browser.equalsIgnoreCase("chrome")) {
			// To launch application in Chrome browser
			System.setProperty("webdriver.chrome.driver",  userDir + "\\Drivers\\ChromeDriver.exe");
			// code to disable notification
			// ChromeOptions options = new ChromeOptions();
			// options.addArguments("--disable-notifications");
			driver = new ChromeDriver();// options
			
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			System.setProperty("webdriver.gecko.driver", userDir + "\\Drivers\\geckoDriver.exe");
			FirefoxOptions options = new FirefoxOptions();
			options.setProfile(new FirefoxProfile());
			options.addPreference("dom.webnotifications.enabled", false);
			driver = new FirefoxDriver(options);
			
			}
		else if(browser.equalsIgnoreCase("edge")) {
			// To launch application in Chrome browser
			
			System.setProperty("webdriver.edge.driver", userDir + "\\Drivers\\msedgedriver.exe");
			 driver=new EdgeDriver();
			// code to disable notification
			// ChromeOptions options = new ChromeOptions();
			// options.addArguments("--disable-notifications");
			// options
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		driver.get("https://webapps.tekstac.com/CustomerRegistration/");

		//sc.close();
		 return driver;
		 

			}
	}
}