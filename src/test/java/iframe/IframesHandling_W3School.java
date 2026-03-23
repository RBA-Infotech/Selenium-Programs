package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IframesHandling_W3School {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		String usrDir = System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver", usrDir + "\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(options);
		

		// Maximizing the Window
		driver.manage().window().maximize();
		
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_numbers");
		
		// another iframe website is - https://jqueryui.com/  then click on button
		/************
		 * 3 ways to locate a iFrame
		 * By Index
		 * By Name or ID
		 * By WebElement
		 * 
		 */
		//driver.switchTo().frame("classFrame");
		
		System.out.println(driver.findElement(By.xpath("//span[text()='JavaScript Numbers']")).getText());

		driver.switchTo().frame("iframeResult");
		
		System.out.println(driver.findElement(By.xpath("//p[contains(text(),'Numbers can be')]")).getText());
	}

}
