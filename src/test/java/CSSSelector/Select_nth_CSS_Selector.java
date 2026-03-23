package CSSSelector;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Select_nth_CSS_Selector {


		    public static void main(String[] args) {
		        // Set the path to the ChromeDriver executable
		        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

		        // Initialize WebDriver
		        WebDriver driver = new ChromeDriver();

		        // Open a webpage
		        driver.get("https://example.com");

		        // Define the CSS selector
		        String cssSelector = ".example";

		        // Specify the desired nth element (1-based index)
		        int n = 3; // for example, locate the 3rd element

		        // Execute JavaScript to locate the nth element
		        WebElement nthElement = (WebElement) ((JavascriptExecutor) driver).executeScript(
		                "return document.querySelectorAll('" + cssSelector + "')[arguments[0]-1]", n);

		        // Perform actions on nth element
		        System.out.println(nthElement.getText()); // Example action: printing text of nth element

		        // Close the WebDriver
		        driver.quit();
		    }
	

}


