package FileUploadDownload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileUpload_JacobApi {

	public static void main(String[] args) {
        // Set the path to the ChromeDriver executable
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		
		String usrDir = System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver", usrDir + "\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(options);

		driver.manage().window().maximize();
		
		driver.get("http://demo.guru99.com/test/autoit.html");		

		driver.findElement(By.id("uploadfile_0")).click();

        // Use JACOB to interact with the file upload dialog
        LibraryLoader.loadJacobLibrary();
        ActiveXComponent activeXComponent = new ActiveXComponent("WScript.Shell");
        Dispatch dispatch = (Dispatch) activeXComponent.getObject();

        // Set the path to the file that you want to upload
        String filePath = "path/to/your/file.txt";

        // Set the file path in the file upload dialog
        Dispatch.call(dispatch, "SendKeys", new Variant(filePath));
        Dispatch.call(dispatch, "SendKeys", new Variant("{ENTER}"));
}
}

