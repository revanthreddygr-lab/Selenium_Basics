package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linktext1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Forgot password?")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("Email")).sendKeys("revanthreddygr@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.name("send-email")).click();
		Thread.sleep(3000);
		driver.close();
		
		
	}

}
