package RobotDemo;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RobotClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		wait(3000);
		
		WebElement loginLink = driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[2]/a"));
		Actions acts = new Actions(driver);
		acts.moveToElement(loginLink)
			.contextClick()
			.perform();

		Robot robot;
		try {
			robot = new Robot();
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			wait(2000);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			wait(2000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		} catch (AWTException e) {
			e.printStackTrace();
		}

		String parentWindow = driver.getWindowHandle();
		System.out.println("Parent windows Unique String: " + parentWindow);

		System.out.println("Unique String of Parent window and child Windows");
		Set<String> allWindows = driver.getWindowHandles();

		for (String oneWindow : allWindows) {
			if (!parentWindow.equals(oneWindow)) {
				driver.switchTo().window(oneWindow);
				wait(3000);
				driver.findElement(By.id("Email")).sendKeys("senthil.natarajan1979@gmail.com");
				wait(2000);
				driver.findElement(By.id("Password")).sendKeys("Asdf@1234");
				wait(2000);
				driver.findElement(By.xpath(
						"/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input"))
						.click();
				wait(2000);
			}
		}
	}

	public static void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
