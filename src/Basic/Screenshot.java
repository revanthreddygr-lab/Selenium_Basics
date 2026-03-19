package Basic;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static void main(String[] args) throws IOException, InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.amazon.in/");
	Thread.sleep(3000);
	TakesScreenshot sc = (TakesScreenshot) driver;
	File ram = sc.getScreenshotAs(OutputType.FILE);
	File dest = new File("./photos/amazon.png");
	FileUtils.copyFile(ram, dest);
	driver.close();
	
	}

}
