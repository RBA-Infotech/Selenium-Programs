package VisibilityOfElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class VisibilityElements {
	WebDriver driver;

	@BeforeMethod
	public void beforeMethod() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}

	@Test
	public void TestDropSelect() throws InterruptedException {

		// isDisplay() - checking select dropdown for security question without selection check box
		boolean securityQuestion = driver.findElement(By.name("hintq5a7ef2e4")).isDisplayed();
				//driver.findElement(By.xpath("//*[@id=\"div_hintQS\"]/table/tbody/tr[2]/td[3]/select")).isDisplayed();
		System.out.println("Security Question displayed? : " + securityQuestion);

		// isSelected() - male radio button
		boolean maleRadioButton = driver.findElement(By.xpath("//input[@value='m']")).isSelected();
		System.out.println("Male Radio Button: " + maleRadioButton);

		// isSelected() - female radio button
		boolean femaleRadioButton = driver.findElement(By.xpath("//input[@value='f']")).isSelected();
		System.out.println("Female Radio Button: " + femaleRadioButton);

		// isEnabled() - male radio button

	}

	@AfterMethod
	public void afterMethod() throws InterruptedException {
		Thread.sleep(6000);
	//	driver.close();
	}

}
