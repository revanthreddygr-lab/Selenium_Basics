package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Npop1 {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions ch = new ChromeOptions();
		ch.addArguments("Start-maximized");
		ch.addArguments("disable-notifications");

		WebDriver driver = new ChromeDriver(ch);
		driver.get("https://www.yatra.com/");
		driver.findElement(By.xpath("(//img[@alt=\"cross\"])[1]")).click();
		driver.findElement(By.xpath("//div[@class=\"css-13lub7m\"]")).click();
		driver.findElement(By.xpath("(//span[text()='25'])[2]")).click();
		Thread.sleep(3000);
		driver.close();
		
	
	}

}
