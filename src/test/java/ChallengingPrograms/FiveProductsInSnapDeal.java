package ChallengingPrograms;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FiveProductsInSnapDeal {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.snapdeal.com/");
		Thread.sleep(3000);

		driver.findElement(By.xpath("//*[@id=\"inputValEnter\"]")).sendKeys("bluetooth headphone");
		Thread.sleep(2000);
		
		driver.findElement(By.className("searchTextSpan")).click();
		Thread.sleep(5000);
		
		List<WebElement> fiveBluetoothName = driver.findElements(By.xpath("//*[@id=\"products\"]/section/div/div[3]/div/a/p"));
		List<WebElement> fiveBluetoothPrices = driver.findElements(By.xpath("//*[@id=\"products\"]/section/div/div[3]/div/a/div/div/span[2]"));
		
 		System.out.println("Totale No of Bluetooth Devices are : " + fiveBluetoothName.size());
		
		System.out.println("The five bluetooth device names are : ");
		
//		int i = 1;
//		for(WebElement bluetooth : fiveBluetoothName) {
//			if(i == 6)
//				break;
//			System.out.println(bluetooth.getText());
//			i++;	
//		}
		
		Iterator bluetoothName = fiveBluetoothName.iterator();
		Iterator bluetoothPrice = fiveBluetoothPrices.iterator();
		
		String price;
		for(int i=1; i<=5; i++) {
			System.out.print(((WebElement)bluetoothName.next()).getText());
			price = ((WebElement)bluetoothPrice.next()).getText();
			if(!price.isEmpty())
				System.out.println("- "+price);
			else {
				System.out.println(" else loop");
				bluetoothPrice.next();
				//bluetoothPrice.next();
				price = ((WebElement)bluetoothPrice.next()).getText();
				System.out.println(" - "+price);
			}
		}
		
	}

}
