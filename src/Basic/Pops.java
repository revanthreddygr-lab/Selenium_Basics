package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pops {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.makemytrip.com/flights/");
	driver.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//span[text()='Departure']")).click();
	driver.findElement(By.xpath("(//p[text()='20'])[1]")).click();
	driver.findElement(By.xpath("//a[text()='Search']")).click();
	Thread.sleep(5000);
	driver.close();
	}

}
