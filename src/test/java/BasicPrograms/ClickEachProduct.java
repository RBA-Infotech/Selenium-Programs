package BasicPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ClickEachProduct {

	WebDriver driver;

	@Test
	public void clickEachProduct() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.apollopharmacy.in/search-medicines/dolo");

		clickingOnTheProduct();
	}

	public void clickingOnTheProduct() {
		try {
			driver.findElement(By.xpath("//div[text()='In-stock']")).click();
			Thread.sleep(2000);

			//WebElement offer10 = driver.findElement(By.xpath("//label[text()='10% Off or more']"));
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			// jse.executeScript("arguments[0].scrollIntoView()",offer10);
			jse.executeScript("window.scrollBy(0,500)");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//label[text()='10% Off or more']")).click();
			Thread.sleep(2000);
			int i = 1;
			List<WebElement> totalProducts = driver.findElements(By.xpath("//div/div/h2[1]"));
			System.out.println("*****Total Products: " + totalProducts.size());

			for (WebElement product : totalProducts) {

				if (i >= 1) {
					WebElement ele = driver.findElement(By.xpath("(//div[1]/descendant::h2[1])[" + i + "]"));
					System.out.println("************** " + i + "th product - " + ele.getText());
					Thread.sleep(1000);
					ele.click();
					Thread.sleep(4000);
					try {
						driver.findElement(By.xpath("//div[text()='Out Of Stock']")).isDisplayed();
					} catch (NoSuchElementException nse) {
						driver.navigate().back();
						Thread.sleep(4000);
					}
					i++;
					if (i == 5)
						break;

				}
			}

		
		} catch (Exception e) {
			System.out.println("******* Exception occurred,  " + e.getMessage());
			e.printStackTrace();
		}
	}

}
