package BasicPrograms;

import java.util.Scanner;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class CrossBrowserDemo {

	public static void main(String[] args) throws InterruptedException {


		// Chrome Driver
		WebDriver driver = null;

		System.out.println("Enter browser name");
		Scanner sc = new Scanner(System.in);
		String browserName = sc.nextLine();

		if (browserName.equalsIgnoreCase("Chrome")) {
//		// To launch application in Chrome browser
			System.setProperty("webdriver.chrome.driver",
					"D:\\RBA Infotech\\4. Course Contents\\Testing Full Stack\\JAR Files\\drivers\\chromedriver.exe");
			driver = new ChromeDriver();
		} else if (browserName.equalsIgnoreCase("firefox")) {
			// To launch application in Firefox browser
			System.setProperty("webdriver.gecko.driver",
					"D:\\RBA Infotech\\4. Course Contents\\Testing Full Stack\\JAR Files\\drivers\\geckodriver.exe");
			driver = new FirefoxDriver();
		} else if (browserName.equalsIgnoreCase("ie")) {
			// To launch application in IE browser
			System.setProperty("webdriver.ie.driver",
					"D:\\RBA Infotech\\4. Course Contents\\Testing Full Stack\\JAR Files\\drivers\\IEDriverServer.exe");
			driver = new InternetExplorerDriver();
		} else if (browserName.equalsIgnoreCase("edge")) {
			// To launch application in Edge browser
			System.setProperty("webdriver.edge.driver",
					"D:\\RBA Infotech\\4. Course Contents\\Testing Full Stack\\JAR Files\\drivers\\msedgedriver.exe");
			driver = new EdgeDriver();
		}else {
			System.out.println("Invalid browser name");
			System.exit(0);
		}
		driver.manage().window().maximize();

		driver.get("https://www.redbus.in/");

		sc.close();
	
	}

}
