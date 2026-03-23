package BasicPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RediffRegister {
	WebDriver driver;

	@BeforeMethod
	public void beforeMethod() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}

	@Test
	public void TestDropSelect() throws InterruptedException {
// driver.findElement(By.cssSelector("//a[@title='Create Rediffmail Account']")).click();
		driver.findElement(By.cssSelector("#tblcrtac > tbody > tr:nth-child(3) > td:nth-child(3) > input[type=text]")).sendKeys("Atish");
		driver.findElement(By.cssSelector("#tblcrtac > tbody > tr:nth-child(7) > td:nth-child(3) > input[type=text]:nth-child(1)")).sendKeys("Atish");
		driver.findElement(By.xpath("//input[@id='newpasswd']")).sendKeys("Lemon");
		driver.findElement(By.xpath("//input[@id='newpasswd1']")).sendKeys("Lemon");
		driver.findElement(By.cssSelector("#div_altemail > table > tbody > tr:nth-child(1) > td:nth-child(3) > input[type=text]")).sendKeys("AA@gmail.com");
		driver.findElement(By.xpath("//input[@id='mobno']")).sendKeys("9353527717");
		
		// selecting day
		Select day = new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Day')]")));
		day.selectByIndex(3);
		Thread.sleep(2000);

		//select month
		Select month = new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Month')]")));
		month.selectByIndex(7);
		// Thread.sleep(2000);
		
		// select year
		Select year = new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Year')]")));
		year.selectByIndex(8);
		// Thread.sleep(2000);
		driver.findElement(By.cssSelector("#tblcrtac > tbody > tr:nth-child(25) > td:nth-child(3) > input[type=radio]:nth-child(1)")).click();
		Select country = new Select(driver.findElement(By.cssSelector("#country")));
		country.selectByVisibleText("Angola");

	}

	@AfterMethod
	public void afterMethod() throws InterruptedException {
		Thread.sleep(6000);
		driver.close();
	}

}
