package SSLCertificate;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.firefox.ProfilesIni;

public class SSLCertificateInFirefox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ProfilesIni prof = new ProfilesIni();
		FirefoxProfile ffProfile = prof.getProfile("myProfile");
		
		ffProfile.setAcceptUntrustedCertificates(true);
		ffProfile.setAssumeUntrustedCertificateIssuer(false);
		
		FirefoxOptions option = new FirefoxOptions();
		option.setProfile(ffProfile);
		
		System.setProperty("webdriver.gecko.driver", ".\\Drivers\\geckodriver.exe");
		
		WebDriver driver = new FirefoxDriver(option);  //option
		
		driver.get("https://expired.badssl.com/");

	}

}
