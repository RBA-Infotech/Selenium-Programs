package XpathLocator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PositoinDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver",".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		driver.get("https://webapps.tekstac.com/CommodityDetails/");
		Thread.sleep(2000);

		List<WebElement> totalLabels = driver.findElements(By.xpath("//*[@id=\"result\"]/table/tbody/tr/td[position() = 1 or position() = 3]"));

		/***************************************************** 
		 * To select odd elements
		    positions() mod 2 = 1
		
			To Select nth product in flipkart ( here 5th product )
			//*[@id="container"]/div/div[3]/div[1]/div[2]/div[position() = 5]/div/div/div/a/div[2]/div[1]/div[1]
			 * 
			 *
			To select odd element in flipkart
			//*[@id="container"]/div/div[3]/div[1]/div[2]/div[position() mod 2 = 1]/div/div/div/a/div[2]/div[1]/div[1]
		
		To select fron nth to mth product
		
		//*[@id="container"]/div/div[3]/div[1]/div[2]/div[position() >= 2 and position() <=6 ]/div/div/div/a/div[2]/div[1]/div[1]
		***********************************************************/
		
		
		System.out.println("Total No of Lables : " + totalLabels.size());
		
		for(WebElement label :  totalLabels) {
			System.out.println(label.getText());
		}
		
	}

}
