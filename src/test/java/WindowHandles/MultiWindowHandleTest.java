package WindowHandles;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MultiWindowHandleTest {
	@Test
	public void MultiWindowTest() {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		WebElement newWindowLink = driver.findElement(By.id("openwindow"));
		newWindowLink.click();

		String parentWindow = driver.getWindowHandle();
		System.out.println("Unique String of Parent Window: " + parentWindow);

		Set<String> totalWindows = driver.getWindowHandles();

		for (String eachWindow : totalWindows) {
			if (!eachWindow.equals(parentWindow))
				driver.switchTo().window(eachWindow);
				System.out.println("Unique String of Child Window: " + eachWindow);
		}
		
		String emailID = driver.findElement(By.xpath("//span[contains(text(),'qaclickacademy')]")).getText();
		System.out.println("Email id: " + emailID);
		
		driver.quit();
	}
}
