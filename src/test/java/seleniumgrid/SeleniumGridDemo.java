package seleniumgrid;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class SeleniumGridDemo {

	public static void main(String[] args) {

		WebDriver driver = null;
		
		String hubURL = "http://localhost:4444";
		System.out.println("Chrome Browser Initiated");
		
		ChromeOptions options = new ChromeOptions();
		
		try {
			System.out.println("Inside try");
			driver = new RemoteWebDriver(new URL(hubURL), options);
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.get("https://www.flipkart.com/");
		
	}

}
