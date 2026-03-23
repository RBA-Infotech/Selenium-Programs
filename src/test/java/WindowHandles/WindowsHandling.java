package WindowHandles;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WindowsHandling {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://cookbook.seleniumacademy.com/Config.html");
		wait(2000);
		
		String parentWindow = driver.getWindowHandle(); // unique string of parent window
		System.out.println("Parent Window: " + parentWindow);
		
		
		driver.findElement(By.id("helpbutton")).click();
		wait(2000);

		Set<String> allWindows = driver.getWindowHandles(); // unique string of Parent window and child window

		for (String eachWindow : allWindows) { // p, ch
			if (!parentWindow.equals(eachWindow)) {
				System.out.println("Child Window: " + eachWindow);
				driver.switchTo().window(eachWindow);
				System.out.println(driver.findElement(By.xpath("/html/body/div/h3")).getText());
			}
		}

		wait(6000);
		driver.close();
		//driver.quit();

	}

	static void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
