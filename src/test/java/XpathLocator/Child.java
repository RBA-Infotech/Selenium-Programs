package XpathLocator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Child {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver;
		
		System.setProperty("webdriver.chrome.driver","D:\\RBA Infotech\\3. Course Contents\\Selenium\\JAR Files\\drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//*[contains(text(),'Create New')]")).click();
		Thread.sleep(2000);
		
		List<WebElement> listOfYears = driver.findElements(By.xpath("//select[@name=\"birthday_year\"]//child::option"));
		
		System.out.println("Total No of Years: "+ listOfYears.size());
		
		for(int i=0; i<listOfYears.size(); i++)
			System.out.println(listOfYears.get(i).getText());
	}

}
