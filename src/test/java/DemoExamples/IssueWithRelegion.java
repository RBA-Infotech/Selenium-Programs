package DemoExamples;

	import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;

	
		public class IssueWithRelegion {

			public static void main(String[] args) throws InterruptedException {
				// TODO Auto-generated method stub

				System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
				
				WebDriver driver = new ChromeDriver();
			
				Thread.sleep(3000);
				driver.manage().window().maximize();
				Thread.sleep(3000);
				driver.get("https://www.jeevansathi.com/register/customreg/15?source=d_b_genlp1&sh1=Meet%20over&sh2=10%20lakh%20profiles&campaignid=669875208&adgroupid=36667840951&matchtype=e&device=c&keyword=jeevansathi&gclid=CjwKCAjw-sqKBhBjEiwAVaQ9a3VGwgE648WCwwlF_uBpj49HpXlYP2d40yVVScURnubnNhywJk5ZyxoC8QcQAvD_BwE");
				driver.findElement(By.id("reg_email")).sendKeys("as6387315944@gmail.com");
				driver.findElement(By.id("reg_password")).sendKeys("Adsf@1324");
				
				// Create object of the Select class
				Select se = new Select(driver.findElement(By.xpath("//*[@id=\"reg_relationship\"]")));
							
				// Select the option by index
				se.selectByIndex(3);
				
				Select se1 = new Select(driver.findElement(By.id("reg_dtofbirth_day")));
				se1.selectByIndex(3);
				Thread.sleep(1000);		
				
				Select se2 = new Select(driver.findElement(By.id("reg_dtofbirth_month")));
				se2.selectByIndex(3);
				Thread.sleep(1000);		
				
				Select se4 = new Select(driver.findElement(By.id("reg_dtofbirth_year")));
				se4.selectByIndex(3);
				Thread.sleep(1000);		
				
				driver.findElement(By.id("reg_height")).click();
				Select se5 = new Select(driver.findElement(By.id("reg_height")));
				se5.selectByIndex(3);
				
				Select se6 = new Select(driver.findElement(By.id("reg_mstatus")));
				se6.selectByIndex(3);
				Thread.sleep(1000);		
				Select se61 = new Select(driver.findElement(By.id("reg_havechild")));
				se61.selectByIndex(3);
				Thread.sleep(1000);		
				Select se7= new Select(driver.findElement(By.id("reg_mtongue")));
				se7.selectByIndex(3);
		        Thread.sleep(1000);		
		        
		        JavascriptExecutor jse = (JavascriptExecutor)driver;
		        jse.executeScript("window.scrollBy(0,200)");
		        
		        driver.findElement(By.xpath("//*[@id=\"reg_religion_chzn\"]/a/span")).click();
		        Thread.sleep(1000);
		        driver.findElement(By.xpath("//*[@id=\"reg_religion_chzn_o_8\"]")).click();
		        Thread.sleep(1000);
//		        driver.findElement(By.xpath("//*[@id=\"reg_religion_chzn\"]/div/div/input")).click();
		        
//		        driver.findElement(By.xpath("//*[@id=\"reg_religion_chzn\"]/a/span")).sendKeys(Keys.ARROW_DOWN);
//		        Thread.sleep(1000);
//		        driver.findElement(By.xpath("//*[@id=\"reg_religion_chzn\"]/a/span")).sendKeys(Keys.ARROW_DOWN);
//		        Thread.sleep(1000);
		        
//		        driver.findElement(By.xpath("//*[@id=\"reg_religion_chzn\"]/div/div/input")).sendKeys("Hindu");
//		        Thread.sleep(2000);
//		        driver.findElement(By.xpath("//*[@id=\"reg_religion_chzn\"]/div/div/input")).sendKeys(Keys.ENTER);
		        
//				Select se71= new Select(driver.findElement(By.id("reg_religion")));
//				se71.selectByVisibleText("Hindu");
				
				Select se9= new Select(driver.findElement(By.id("//*[@id=\"reg_caste\"]")));
				se9.selectByIndex(1);
				Thread.sleep(1000);		
				
				
				Select se10= new Select(driver.findElement(By.xpath("reg_city_res")));
				se10.selectByIndex(1);
				Thread.sleep(1000);		
				
				driver.findElement(By.id("reg_email")).sendKeys("6387315944");
				driver.findElement(By.name("submit_pg1")).click();
				
				try {
					Thread.sleep(10000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				driver.close();  // to close the current browser
				
				// driver.quit();  // to close all opened browser
				
				
			}
		}


