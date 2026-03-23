package SelectDateGoIndigo;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectData {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver","D:\\RBA Infotech\\3. Course Contents\\Selenium\\JAR Files\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();

		// Loading the website 
		driver.get("https://www.goindigo.in/");
		
		driver.findElement(By.xpath("//*[@id=\"orSrcModal\"]/div/div/div[2]/div/div/div/div/div/div[2]/div[1]")).sendKeys("Bengaluru");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"orSrcModal\"]/div/div/div[2]/div/div/div/div/div/div[2]/div[1]")).sendKeys(Keys.ENTER);
		
		driver.findElement(By.xpath("//*[@id=\"orDestModal\"]/div/div/div[2]/div/div/div/div/div/div[3]")).sendKeys("Chennai");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"orDestModal\"]/div/div/div[2]/div/div/div/div/div/div[3]")).sendKeys(Keys.ENTER);

		//*[@id="dp1606470794085"]/div/div[1]/table/tbody/tr[5]/td[2]/a
		
		//*[@id="dp1606470794085"]/div/div[1]/table/tbody//td/a

		Thread.sleep(3000);
		
		List<WebElement> days = driver.findElements(By.xpath("//*[@id=\"dp1606470794085\"]/div/div[1]/table/tbody//td/a"));

		System.out.println("Total Days: " + days.size());
		
		for(WebElement day : days) {
			
			System.out.println(day.getText());
		}
		
	}
}