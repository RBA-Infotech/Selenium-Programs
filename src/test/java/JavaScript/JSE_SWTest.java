package JavaScript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class JSE_SWTest {
  @Test
  public void f() {
	  
	  
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://swtestacademy.com/javascriptexecutor-in-selenium/");
	  
	  System.out.println("get text: " + driver.findElement(By.xpath("//strong[text()='Selenium JavascriptExecutor interface']")).getText());
  }
}
