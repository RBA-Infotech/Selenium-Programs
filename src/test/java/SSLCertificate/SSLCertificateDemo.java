package SSLCertificate;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SSLCertificateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Create instance of ChromeOptions Class
		ChromeOptions handlingSSL = new ChromeOptions();

		handlingSSL.setAcceptInsecureCerts(true);

		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(handlingSSL);
		driver.manage().window().maximize();

		// Launching the URL
		driver.get("https://expired.badssl.com/");
		System.out.println("The page title is : " + driver.getTitle());
		//driver.quit();
	}

}
