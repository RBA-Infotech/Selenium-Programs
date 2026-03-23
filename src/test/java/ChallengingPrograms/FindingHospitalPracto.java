package ChallengingPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FindingHospitalPracto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver;
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.justdial.com/");
	
		
		List l1;   // Hopitail name
		List l2    // rating
		
		for(int i =0; i< l2.size(); i++) {
			if(l2.get(i).getText() > 3.5))
			sop(l1.get(i).getText()) // print hospital name
		}
	}

}
