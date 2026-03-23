package JavaScript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("http://www.worldslongestwebsite.com/");
		Thread.sleep(3000);

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		// to scroll down by particular pixel
		jse.executeScript("window.scrollBy(0,2600)"); // (200,0)
		Thread.sleep(3000);

		// to scroll down to perticular webelement
		jse.executeScript("arguments[0].scrollIntoView()",
				driver.findElement(By.xpath("//*[@id=\"visitorLines\"]/div[185]/p[3]")));
		
		// to scroll down to bottom of the page
		jse.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(5000);

		Thread.sleep(5000);

		// to scroll up to top of webpage -
		jse.executeScript("window.scrollBy(0, -document.body.scrollHeight)");

//		String sText = jse.executeScript("return document.documentElement.innerText;").toString();
//		System.out.println("Inner Text is: " + sText);

	}

}
