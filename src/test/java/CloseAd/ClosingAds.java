package CloseAd;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class ClosingAds {
	
		public static void main(String[] args) throws InterruptedException {
			WebDriver driver=null;
		//	String s;
			String currDir = System.getProperty("user.dir");
			Scanner sc = new Scanner(System.in);
			String browserName = sc.nextLine();
			if(browserName.equalsIgnoreCase("chrome")) 
			{ 
				System.setProperty("webdriver.chrome.driver", currDir+ "\\Drivers\\chromedriver.exe");
				driver = new ChromeDriver();
		}
			else if(browserName.equalsIgnoreCase("firefox")) {
				System.setProperty("webdriver.gecko.driver", currDir+ "\\Drivers\\geckodriver.exe");
				driver = new FirefoxDriver();
	}
			
			driver.get("https://www.eduvidya.com/");
			driver.manage().window().maximize();
			driver.findElement(By.xpath("//body/div[@id='container']/div[1]/div[2]/ul[1]/li[2]/a[1]")).click();
			//Thread.sleep(2000);
			//driver.findElement(By.xpath("//select[@id='ddl_Category']")).click();
			
/*			Thread.sleep(3000);
			Actions builder = new Actions(driver);
			
			WebElement closeButton = driver.findElement(By.xpath("//*[@id=\"dismiss-button\"]/div/span"));
			
			Action act = builder
					.moveToElement(closeButton)
					.click()
					.build();
			
			act.perform();
			
			//driver.findElement(By.xpath("//*[@id=\"dismiss-button\"]/div/span")).click();
	*/
			
//			driver.navigate().to("https://www.eduvidya.com/Colleges-in-India.aspx");
//
//			Select courseList = new Select(driver.findElement(By.xpath("//*[@id=\"ddl_Category\"]")));
//		
//			courseList.selectByIndex(3);
		
		
			driver.navigate().back();
			driver.navigate().forward();
			driver.navigate().refresh();
			
		}
		
	}
	
	

