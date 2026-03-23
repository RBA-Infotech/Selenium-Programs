package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframesHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://docs.oracle.com/javase/7/docs/api/");
		
		// another iframe website is - https://jqueryui.com/  then click on button
		/************
		 * 3 ways to locate a iFrame
		 * By Index
		 * By Name or ID
		 * By WebElement
		 * 
		 */
		//driver.switchTo().frame("classFrame");
		
		System.out.println("Total No of Frames: " +  driver.findElements(By.tagName("frame")).size());

		System.out.println("Title = " + driver.getTitle());
		System.out.println("Current Frame: " + driver.findElement(By.tagName("frame")).getAttribute("src"));
		// switch to frame by index
		//driver.switchTo().frame(2);
		
		// switch to frame by name
		driver.switchTo().frame("classFrame");
		
		System.out.println(driver.findElement(By.xpath("/html/body/div[3]/h1")).getText());	
		Thread.sleep(2000);
		
		// To switch back to the parent frame
		driver.switchTo().parentFrame();
		
		// To switch back to the main / most parent frame
		driver.switchTo().defaultContent();	
	}

}
