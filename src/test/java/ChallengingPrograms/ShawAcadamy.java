package ChallengingPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShawAcadamy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String usrDir = System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver", usrDir + "\\Drivers\\chromedriver.exe");
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		
		driver.get("https://www.shawacademy.com/app/en/login");
		
		
		
		driver.findElement(By.id("formBasicEmail")).sendKeys("ponnasupriya27@gmail.com ");
		driver.findElement(By.id("formBasicPassword")).sendKeys("8106879207");
		driver.findElement(By.xpath("//*[@id=\"gatsby-focus-wrapper\"]/div/div[1]/div/div/form/button")).click();
			
		WebDriverWait wait = new WebDriverWait(driver,20);
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"ae80a578\"]/div/img")));
//		driver.findElement(By.xpath("//*[@id=\"webklipper-publisher-widget-container-notification-close-div\"]/span")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"gatsby-focus-wrapper\"]/div/div[1]/div/div[2]/div/div[1]/div[4]/div[2]/div[1]/div/div[2]/div/div/div[2]/div[1]/h1")));
		driver.findElement(By.xpath("//*[@id=\"gatsby-focus-wrapper\"]/div/div[1]/div/div[2]/div/div[1]/div[4]/div[2]/div[1]/div/div[2]/div/div/div[1]/i")).click();
		
	}
	

}
