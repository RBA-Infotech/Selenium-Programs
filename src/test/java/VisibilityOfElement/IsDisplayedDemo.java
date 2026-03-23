package VisibilityOfElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayedDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver(); // edge browser is opened
		driver.manage().window().maximize();
		driver.get("https://www.w3schools.com/css/tryit.asp?filename=trycss_visibility_hidden");

		Thread.sleep(3000);
		boolean isTextDisplayed = driver.findElement(By.xpath("//h1[contains(text(),'a hidden')]")).isDisplayed();
		
		System.out.println("is the Text Displayed: " + isTextDisplayed);
		
	}

}
