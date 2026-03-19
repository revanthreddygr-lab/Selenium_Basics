package Basic;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataDriven {

	public static void main(String[] args) throws IOException {

	Properties p = new Properties();
	FileInputStream file =new FileInputStream("./data.properties");
	p.load(file);
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get(p.getProperty("url"));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.id("Email")).sendKeys(p.getProperty("username"));
	driver.findElement(By.id("Password")).sendKeys(p.getProperty("password"));
	driver.findElement(By.xpath("//input[@value=\"Log in\"]")).click();
	driver.findElement(By.linkText("Log out")).click();
	driver.close();
	
	}

}
