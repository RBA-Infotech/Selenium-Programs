package BasicPrograms;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DynamicIDFaceBook{
	
	public static void main(String a[]) throws InterruptedException {
		
		String usrDir = System.getProperty("user.dir");
		
		System.out.println("User Dir: " + usrDir);
		
		System.setProperty("webdriver.chrome.driver", usrDir + "\\Drivers\\chromedriver.exe");
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(options);
		
		//WebDriver driver = new ChromeDriver();
		
		//driver.manage().deleteAllCookies();
		
		driver.manage().window().maximize();
		
		driver.get("https://en-gb.facebook.com/");
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
//		System.out.println(driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/div/div[1]/h2")).getText());
//		
//		System.out.println(driver.findElement(By.id("email")).getAttribute("placeholder"));
		// entering user name
		driver.findElement(By.id("email")).sendKeys("senthil.natarajan1979@gmail.com");
		//driver.findElement(By.id("email")).clear();
		
//		WebElement email = driver.findElement(By.id("email"));
//		email.sendKeys("senthil_natarajan79@yahoo.in");
				
		Thread.sleep(2000);
		
		driver.findElement(By.name("pass")).sendKeys("Asdf@1234");
		Thread.sleep(2000);
		
		driver.findElement(By.name("login")).click();
		
		
		// xpath to validate the name Senthil
		
		//*[@id="mount_0_0_Xe"]/div/div[1]/div/div[2]/div[4]/div[1]/div[4]/a/div[2]
		
		
		//driver.findElement(By.id("email")).getAttribute(arg0)
		
//		String errMsg = driver.findElement(By.xpath("//*[@id=\"email_container\"]/div[2]")).getText()
//		sop(errMsg)
		
		//driver.close();
		
	}
}