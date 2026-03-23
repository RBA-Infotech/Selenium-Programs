package BasicPrograms;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandleDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//WebDriverManager.
		WebDriver driver = new ChromeDriver();
		
		String parentWindow = driver.getWindowHandle();
		
		Set<String> allWindows = driver.getWindowHandles();
		
		for (String string : allWindows) {
			if(!string.equals(parentWindow)) {
				
			}
			
		}
		
	}

}
