package WebTable;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class DynamicTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver(); // new FireFoxDriver();
		driver.manage().window().maximize();
		
		driver.get("https://money.rediff.com/gainers/bsc/daily/groupa");
		
		// to fetch all the company names
		List<WebElement> totalCompanies = driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr/td[1]"));

		System.out.println("Total No of Companies: " + totalCompanies.size());
		
		
		for (WebElement obj : totalCompanies) {
		
			System.out.println(obj.getText());
		}
	
		
	}

}
