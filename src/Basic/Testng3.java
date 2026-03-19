package Basic;

import java.time.Duration;
import org.testng.annotations.Test;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Testng3 {
	public WebDriver driver;
	@BeforeMethod
		public void Openapp()
		{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/login");
		}
		@Test
		public void tc1()
		{
			driver.findElement(By.id("Email")).sendKeys("reddygrrevanth@gmail.com");
			driver.findElement(By.id("Password")).sendKeys("Nani@2005");
			driver.findElement(By.xpath("//input[@value=\"Log in\"]")).click();
			@Nullable
			String t = driver.getTitle();
			Reporter.log(t,true);
			@Nullable
			String c = driver.getCurrentUrl();
			Reporter.log(c,true);
		}
		@AfterMethod
		public void Closeapp()
		{
			driver.close();
		}
	}
