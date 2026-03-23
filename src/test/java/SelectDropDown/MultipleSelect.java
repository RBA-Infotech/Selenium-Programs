package SelectDropDown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleSelect {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("http://cookbook.seleniumacademy.com/Config.html");
		Thread.sleep(2000);
		
		Select multiSelect = new Select(driver.findElement(By.xpath("//*[@id=\"tabs-1\"]/p[4]/select")));
		
		multiSelect.selectByIndex(0);
		
		Thread.sleep(2000);
		
		multiSelect.selectByValue("rd");
		
		Thread.sleep(2000);
		
		multiSelect.selectByVisibleText("Silver");
		
	}

}
