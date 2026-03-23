package BasicPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FildElementsTecstac {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://webapps.tekstac.com/InvoiceUpdates/");

		// driver.findElement(By.xpath("//*[@id=\"name\"]"))

		Thread.sleep(2000);

		List<WebElement> catagory = driver
				.findElements(By.xpath("/html/body/div[2]/div[1]/div[2]/form/table/tbody/tr[5]/td[2]/select/option"));

		System.out.println("Total No of Catagories: " + catagory.size());
		for (int i = 0; i < catagory.size(); i++)
			System.out.println(catagory.get(i).getText());
	}

}
