package BasicPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FindElementVsFindElements1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://leafground.com/pages/Dropdown.html");
		
		// Maximing the Window
		driver.manage().window().maximize();
	
		List<WebElement> totalOptions = driver.findElements(By.xpath("//*[@id=\"dropdown1\"]/option"));
	
		System.out.println("Total No of Options: " + totalOptions.size());
		
		System.out.println("The options are");
		
		for (WebElement element : totalOptions) {
			System.out.println(element.getText());
		}
		
		for(int i=0; i<totalOptions.size(); i++) {
			System.out.println(totalOptions.get(i).getText());
		}
		
	}

}
