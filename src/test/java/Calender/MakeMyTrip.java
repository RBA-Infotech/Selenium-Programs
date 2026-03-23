package Calender;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MakeMyTrip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
		System.out.println("Enter no of days from current date");
		Scanner sc = new Scanner(System.in);
		int days = sc.nextInt();
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.makemytrip.com/");
		wait(2000);
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div/div/div[2]/div[1]/div[3]/label/p[1]/span[2]")).click();
		
		
		String futureDate = addDays(days);
		
		wait(3000);
		driver.findElement(By.xpath("//*[@aria-label='" + futureDate + "']")).click();  
		//Tue Sep 13 2022
		
		wait(2000);
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div/main/div[9]/span")).click();
		wait(2000);
		
		//clicking on Search button
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div/div/div[2]/p/a")).click();
	}

	static void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	static String addDays(int days) {
		Calendar cal = Calendar.getInstance();
		
		SimpleDateFormat sdf = new SimpleDateFormat("E MMM dd yyyy");
		
		System.out.println("Current Date using Calender: "+ sdf.format(cal.getTime()));
		
		cal.add(Calendar.DAY_OF_MONTH, days);	
		String futureDate = sdf.format(cal.getTime());
		System.out.println(days + " days from Current Date: "+ futureDate);
		
		return futureDate;
	}
}
