package SelectDropDown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectDropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://en-gb.facebook.com/");


		// to click on Create New Account
		driver.findElement(By.xpath("//*[starts-with(@id,'u_0_0')]")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.name("firstname")).sendKeys("Senthil");

		Thread.sleep(2000);

		/**********************
		 * 
		 * 3 ways to select value from dropdown 
		 * 
		 * 1. selectByIndex() 
		 * 2. selectByValue() 
		 * 3. selectByVisibleText();
		 * 
		 * to select multiple values https://demoqa.com/select-menu
		 * http://cookbook.seleniumacademy.com/Config.html
		 ************************/
		// To Select value from Drop Down box

		Select date = new Select(driver.findElement(By.id("day")));

		// 3 ways to select the value from the drop down button
		// 7th value will be selected
		date.selectByIndex(4);

		Thread.sleep(2000);

		Select month = new Select(driver.findElement(By.id("month")));

		month.selectByVisibleText("Jun");

		Thread.sleep(3000);
		month.selectByValue("10");

		// to display all the options
		month.getOptions();

		// to display all selected options
		month.getAllSelectedOptions();

		// to display first selected options
		month.getFirstSelectedOption();

		// to check if multiple options can be selected
		month.isMultiple();

	}

}
