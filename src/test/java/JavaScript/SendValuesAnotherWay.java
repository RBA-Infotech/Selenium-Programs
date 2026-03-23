package JavaScript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendValuesAnotherWay {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");

		JavascriptExecutor jse = (JavascriptExecutor)driver;
		
		WebElement email = driver.findElement(By.id("email"));
		WebElement pass = driver.findElement(By.id("pass"));
		
		// enter user name
		jse.executeScript("arguments[0].value='senthil.natarajan1979@gmail.com';arguments[1].value='Asdf@12345';", email,pass);  
		wait(2000);
		
		 jse.executeScript("alert('enter correct login credentials to continue');");
		
		
		/**************
		 * 
		 * to get text
		 * String text = js.executeScript("return document.getElementById('main').innerHTML").toString();
		 * 
		 * to click checkbox
		 * js.executeScript(�document.getElementByID(�element id �).checked=true;�);
		 * 
		 * to refresh or reload
		 * js.executeScript(�location.reload()�); 
		 * or
		 * js.executeScript(�history.go(0)�);
		 * 
		 * to go back to previous page
		 * js.executeScript("history.go(-1)") or js.executeScript("history.back()")
		 * 
		 * to go to one forward page
		 * js.executeScript("history.go(1)") or js.executeScript("history.forward()")
		 * 
		 * to display alert window
		 * js.executeScript("alert('enter correct login credentials to continue');");
		 * 
		 * to get title
		 * js.executeScript("return document.title;").toString();
		 * 
		 * to get domain
		 * js.executeScript("return document.domain;").toString();
		 * 
		 * to get URL
		 * js.executeScript("return document.URL;").toString();
		 * 
		 *  To click on a SubMenu which is only visible on mouse hover on Menu
		 * js.executeScript("$('ul.menus.menu-secondary.sf-js-enabled.sub-menu li').hover()");
		 * 
		 * To navigate to a different page using Javascript
		 * js.executeScript("window.location = 'https://www.softwaretestingmaterial.com");
		 * 
		 * To find a hidden element
		 * js.executeScript("arguments&#91;0].click();", element);
		 * 
		 * 
		 * 
		 **************/
		
	}
	
	static void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
