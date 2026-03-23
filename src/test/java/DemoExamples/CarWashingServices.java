package DemoExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CarWashingServices {

public static void main(String[] args) throws InterruptedException {
String userDir = System.getProperty("user.dir");
//System.out.println(userDir);
System.setProperty("webdriver.chrome.driver",userDir+"\\Drivers\\chromedriver.exe");
WebDriver driver=new ChromeDriver();
driver.get("https://www.justdial.com/");
driver.findElement(By.id("srchbx")).sendKeys("Car Washing Services");
Thread.sleep(3000);
driver.findElement(By.id("srchbx")).sendKeys(Keys.ENTER);
Thread.sleep(3000);
driver.findElement(By.xpath("//*[@id=\"search\"]/button")).click();

driver.findElement(By.xpath("/html/body/app-root/app-oneway/div[1]/main/div/div/div[3]/div[3]/div/div[2]/span"));

List<WebElement> totalNoOfFlights = driver.findElements(By.xpath("/html/body/app-root/app-oneway/div[1]/main/div/div/div[3]/child::div"));

for(int i=3; i <= totalNoOfFlights.size(); i++ ) {

driver.findElement(By.xpath("/html/body/app-root/app-oneway/div[1]/main/div/div/div[3]/div[" + i + "]/div/div[2]/span")).getText();


///html/body/app-root/app-oneway/div[1]/main/div/div/div[3]/div[4]/div/div[2]/span
///html/body/app-root/app-oneway/div[1]/main/div/div/div[3]/div[5]/div/div[2]/span
//
///html/body/app-root/app-oneway/div[1]/main/div/div/div[3]/div[32]/div/div[2]/span

}

for()


}
}