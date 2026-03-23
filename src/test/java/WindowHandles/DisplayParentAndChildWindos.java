package WindowHandles;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DisplayParentAndChildWindos {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://cookbook.seleniumacademy.com/Config.html");
		
		// Maximing the Window
		driver.manage().window().maximize();
		
		String parentWindow = driver.getWindowHandle();
		
		System.out.println("Parent Window Title = " + driver.getTitle());
//		System.out.println("Parent Window = "+driver.switchTo().window(parentWindow).getTitle());
		
		Thread.sleep(2000);
		driver.findElement(By.id("helpbutton")).click();
		Thread.sleep(2000);
	    driver.findElement(By.id("chatbutton")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.id("visitbutton")).click();
		
	    Thread.sleep(2000);
		Set<String> s1 = driver.getWindowHandles();  //List of String objects
		
		System.out.println("All Windows = ");
		
		for(String oneWindow : s1) {
			
			String titleOfWindow = driver.switchTo().window(oneWindow).getTitle();
			
			System.out.println(titleOfWindow + " Unique String is --> " + oneWindow );
			
			if(titleOfWindow.equalsIgnoreCase("Visit Us")) {
				System.out.println("Visit Us Window is opended");
				driver.close();
			}
		}
	
		driver.switchTo().window(parentWindow);
		Thread.sleep(4000);
		driver.quit();
		
		
	/*************************
	 * To open new tab and switch
	 * driver.switchTo().newWindow(WindowType.TAB);
		
		To open new Window and switch
		driver.switchTo().newWindow(WindowType.WINDOW);
	 * 
	 * **********************/
	 
	}

}
