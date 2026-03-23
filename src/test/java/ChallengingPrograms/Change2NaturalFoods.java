package ChallengingPrograms;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Change2NaturalFoods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://change2naturalfoods.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
		WebDriverWait wait = new WebDriverWait(driver, 60);
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@id=\"navbar_header_9\"]/div/ul/li[5]/a")));
		
		System.out.println(driver.findElement(By.xpath("//*[@id=\"navbar_header_9\"]/div/ul/li[5]/a")).isDisplayed());
		
		
		driver.findElement(By.xpath("//*[@id=\"navbar_header_9\"]/div/ul/li[5]/a")).click();
	}

}
