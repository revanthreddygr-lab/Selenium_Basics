package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PartialLink {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/?hl=en");
		driver.findElement(By.linkText("Forgot password?")).click();
		driver.navigate().back();
		driver.findElement(By.id("_r_a_")).sendKeys("revanthreddy_gr");
		driver.findElement(By.id("_r_d_")).sendKeys("Revanth@123");
		driver.close();
		
		
	}

}
