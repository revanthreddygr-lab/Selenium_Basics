package Basic;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.flipkart.com/");
	Thread.sleep(5000);
	driver.findElement(By.xpath("//span[@class=\"b3wTlE\"]")).click();
	Thread.sleep(3000);
	driver.findElement(By.name("q")).sendKeys("rajput dress for men wedding");
	Thread.sleep(3000);
	List<WebElement> autos = driver.findElements(By.xpath("//ul/li//a"));
	System.out.println(autos.size());
	for(WebElement b:autos)
	{
		System.out.println(b.getText());
	}
	driver.close();
	}

}
