package XpathLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteAndRelativeXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(); // new FireFoxDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.goibibo.com/flights/");
		
		//driver.findElement(By.className("sc-dJjYzT cjzxWN fswWidgetTitle")).click();
		
		// Clicking on Date filed
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/div[1]/div[3]/div/p[1]")).click();
		// Absolute Xpath - /html/body/div[1]/div/div[2]/div[2]/div/div[1]/div[3]/div/p[1]
		
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// Seleting Date 
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/div[1]/div[3]/div[2]/div[2]/div/div/div[2]/div[1]/div[3]/div[3]/div[1]/p")).click();
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// clicking on Done button
		driver.findElement(By.className("fswTrvl__done")).click();
		
	}

}
