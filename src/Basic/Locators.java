package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/login");
		Thread.sleep(3000);
		driver.findElement(By.id("Email")).sendKeys("revanthreddygr@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("********");
		driver.findElement(By.className("button-1 login-button")).click();
		Thread.sleep(3000);
		driver.close();
	
	}

}
