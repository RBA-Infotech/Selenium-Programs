package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagNameLocatorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.amazon.in/");

		// Maximing the Window
		driver.manage().window().maximize();

		List<WebElement> totalAnchorTags = driver.findElements(By.tagName("a"));

		System.out.println("Total no of Anchor Tags are: " + totalAnchorTags.size());

		System.out.println("List of Href Values are: ");
		for (WebElement element : totalAnchorTags) {

			System.out.println(element.getDomAttribute("href"));

		}

	}

}





