package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Display {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement search = driver.findElement(By.id("APjFqb"));
		if(search.isDisplayed())
		{
			System.out.println("Pass : it is displayed");
			search.sendKeys("selenium");
			search.sendKeys(Keys.ENTER);
		}
		else
	{
			System.out.println("Fail: it is not displayed");
	}
		Thread.sleep(3000);
		//driver.close();
	}

}
