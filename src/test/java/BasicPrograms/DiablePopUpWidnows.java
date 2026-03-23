package BasicPrograms;

import java.util.Arrays;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

public class DiablePopUpWidnows {

	@Test
	public void disablePopUp() {
		
	ChromeOptions options = new ChromeOptions();
	options.setExperimentalOption("excludeSwitches",Arrays.asList("disable-popup-blocking"));
	DesiredCapabilities desiredCaps = new DesiredCapabilities();
	desiredCaps.setCapability(ChromeOptions.CAPABILITY, options);
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.makemytrip.com/");
}
}
