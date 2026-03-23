package ChallengingPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PopupWindow_Pepperfry {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String currDir = System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver",currDir + "\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://www.pepperfry.com/");
		
		WebDriverWait wait = new WebDriverWait(driver, 50);
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"formSubmit-popup_reg_form\"]")));
		
		driver.findElement(By.xpath("//*[@id=\"regPopUp\"]/a")).click();
		
		

		
		
	}

}
