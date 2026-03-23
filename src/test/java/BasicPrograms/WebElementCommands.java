package BasicPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebElementCommands {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.facebook.com/");

		// sendKeys() to type the text in text box
		driver.findElement(By.id("email")).sendKeys("senthil.natarajan1979@gmail.com");

		// click() to perform click operation
		driver.findElement(By.id("email")).click();

		// clear() to clear the text in the text box
		driver.findElement(By.id("email")).clear();

		// getText() to get the text of the web element
		driver.findElement(By.id("email")).getText();

		// getAttribute() to get the value of any attribute
		driver.findElement(By.id("email")).getAttribute("class");

		// getCssValue() to get the value of css property
		driver.findElement(By.id("email")).getCssValue("font-type");

		// to take screenshot of webelement
		driver.findElement(By.id("email")).getScreenshotAs(null);

		// getSize() to get the width and hight of the element
		driver.findElement(By.id("email")).getSize();

		// to give top-left corner of the element
		driver.findElement(By.id("email")).getLocation();

		// to check if element is displayed, enabled, selected.
		driver.findElement(By.id("email")).isDisplayed();
		driver.findElement(By.id("email")).isEnabled();
		driver.findElement(By.id("email")).isSelected();

		// to get tagname
		driver.findElement(By.id("email")).getTagName();

	}

}
