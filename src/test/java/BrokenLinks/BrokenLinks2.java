package BrokenLinks;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class BrokenLinks2 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        List<WebElement> links = driver.findElements(By.tagName("a"));

        System.out.println("Total links: " + links.size());

        for (WebElement link : links) {

            String url = link.getDomAttribute("href");

            // Ignore empty or javascript links
            if (url == null || url.isEmpty() || url.startsWith("javascript")) {
                continue;
            }

            try {
                HttpURLConnection connection =
                        (HttpURLConnection) new URL(url).openConnection();

                connection.setConnectTimeout(5000);
                connection.connect();

                int statusCode = connection.getResponseCode();

                if (statusCode >= 400) {
                    System.out.println(url + " → BROKEN (" + statusCode + ")");
                } else {
                    System.out.println(url + " → VALID (" + statusCode + ")");
                }

            } catch (Exception e) {
                System.out.println(url + " → ERROR");
            }
        }

        driver.quit();
    }
}
