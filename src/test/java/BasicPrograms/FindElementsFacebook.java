package BasicPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FindElementsFacebook {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		String currDir = System.getProperty("user.dir");
		
		System.setProperty("webdriver.chrome.driver",currDir + "\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
				
		driver.get("https://en-gb.facebook.com/");
		
		// Maximing the Window
		driver.manage().window().maximize();
		
		//To pause the program for mentioned msec
		//Thread.sleep(2000);
		
		//to click on Create New Account
		driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[1]/div/div/div/div[2]/div/div[1]/form/div[5]/a")).click();

		Thread.sleep(2000);
		driver.findElement(By.name("firstname")).sendKeys("Senthil");
		
		// To Select value from Drop Down box
		//List<WebElement> listOfMonths = driver.findElements(By.name("birthday_month"));
		
		List<WebElement> listOfMonths = driver.findElements(By.xpath("//*[@id=\"month\"]/option"));
		
		System.out.println("Total No of Months: "+ listOfMonths.size());
		
		for(int i=0; i<listOfMonths.size(); i++) {
			
		System.out.println(listOfMonths.get(i).getText());
		}
	}

}
