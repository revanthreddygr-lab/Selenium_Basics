package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Enabled {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement ele = driver.findElement(By.cssSelector("input[class='button-1 login-button']"));
		
		if(ele.isEnabled())
		{
			System.out.println("Pass : it is enabled");
			ele.click();
		}
		else
		{
			System.out.println("Fail: it is not enabled");
		}
		Thread.sleep(3000);
		
		WebElement ele1 = driver.findElement(By.id("RememberMe"));
		if(ele1.isSelected())
		{
			System.out.println("Pass : it is selected");
		}
		else
		{
			System.out.println("Fail: it is not selected");
		}
		driver.close();
	}

}
