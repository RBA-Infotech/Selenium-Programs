package CSSSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSWithClass1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		String usrDir = System.getProperty("user.dir");
		WebDriver driver;
		
		System.setProperty("webdriver.chrome.driver", usrDir+ "\\Drivers\\chromedriver.exe");
		//System.setProperty("webdriver.gecko.driver", currDir+ "\\Drivers\\geckodriver.exe");
		
		driver = new ChromeDriver();
		//driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		// to click on Login button
		//driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div[1]/div[2]/div[3]/div/div/div/a")).click();
		//*[@id="container"]/div/div[1]/div[1]/div[2]/div[3]/div/div/div/a
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[2]/div/form/div[1]/input")).sendKeys("9094018902");
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[2]/div/form/div[2]/input")).sendKeys("RisTha15#f1");
		//								 _2IX_2- _3mctLh VJZDxU
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[2]/div/form/div[4]/button")).click();
		
		Thread.sleep(4000);
		
		// using CSS Selector for class name
		driver.findElement(By.cssSelector("._3704LK")).sendKeys("Laptop");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("._3704LK")).sendKeys(Keys.ENTER);

	}

}
