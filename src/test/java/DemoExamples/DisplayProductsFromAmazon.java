package DemoExamples;

import java.util.List;

		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DisplayProductsFromAmazon {

	static WebDriver driver;
	static List<WebElement> products;
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

//				String currDir = System.getProperty("user.dir");
//				
//				System.setProperty("webdriver.chrome.driver", currDir + "\\Drivers\\chromedriver.exe");
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
				driver.manage().window().maximize();
				
				driver.get("https://www.amazon.com/");
				driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Laptop");
				driver.findElement(By.id("nav-search-submit-button")).click();
				
				//Thread.sleep(4000);
				
				products = driver.findElements(By.xpath("//span[@class='a-size-medium a-color-base a-text-normal']"));
				
				System.out.println("Total No of Products: " + products.size());
				
				int i=0;
//				for(WebElement prod : products) {
//					System.out.println("Product "+ i++ + "\t" + prod.getText());
//				}
				
				for(int j=0; j<5; j++) {
					i++;
		    	System.out.println(i + ") "+driver.findElement(By.xpath("//div[@data-index="+j+"]/descendant::span[@class='a-size-medium a-color-base a-text-normal']")).getText());
		    	System.out.println("Price is "+driver.findElement(By.xpath("//div[@data-index="+j+"]/descendant::span[@class='a-price-whole']")).getText()+"\n");
				}
		    	
				//products = driver.findElements(By.xpath("//*[@id=\"search\"]/div[1]/div/div[1]/div/span[3]/div[2]/div[i]/div/span/div/div/div[2]/div[2]/div/div/div[1]/h2/a/span")); 
						
						//driver.findElements(By.className("a-size-mini a-spacing-none a-color-base s-line-clamp-2")); 
						
						//driver.findElements(By.xpath("//[@id=\"search\"]/div[1]/div/div[1]/div/span[3]/div[2]/child::[position() >= 1 and position() <= 5]"));
				
				
//				for(int i=3; i < 10; i++) {
//					
//					String prod = driver.findElement(By.xpath("//*[@id=\"search\"]/div[1]/div/div[1]/div/span[3]/div[2]/div[" + i + "]/div/span/div/div/div[2]/div[2]/div/div/div[1]/h2/a/span")).getText();
//					System.out.println(" Product " + i + " --> " + prod);
//					}
//				
				
			    
			}

}
