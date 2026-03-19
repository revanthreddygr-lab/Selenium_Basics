package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Endtoend {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://paytm.com/");
	driver.findElement(By.xpath("//span[@title=\"Sign In\"]")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//img[@alt=\"close\"]")).click();
	WebElement rec = driver.findElement(By.xpath("(//li[@class=\"_2Szju\"])[1]"));
	Actions a =new Actions(driver);
	a.moveToElement(rec).perform();
	driver.findElement(By.xpath("(//a[@href=\"https://paytm.com/water-bill-payment\"])[1]")).click();
	Thread.sleep(3000);
	driver.quit();
	
	}

}
