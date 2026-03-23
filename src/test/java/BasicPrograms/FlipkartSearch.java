package BasicPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class FlipkartSearch {
  @Test
  public void flipkartSearchTest() {
	  
	  WebDriver driver = new ChromeDriver();
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

      driver.manage().window().maximize();
     // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

      driver.get("https://www.flipkart.com/");
      
      WebElement searchBox = wait.until(
              ExpectedConditions.elementToBeClickable(By.name("q")));

      searchBox.sendKeys(Keys.CONTROL + "a");
      searchBox.sendKeys(Keys.DELETE);
      searchBox.sendKeys("laptop");
      searchBox.sendKeys(Keys.ENTER);

      

     // driver.quit();

  }
}
