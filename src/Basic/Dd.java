package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Dd {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebElement source = driver.findElement(By.linkText("Register"));
	WebElement target = driver.findElement(By.id("small-searchterms"));
	
	Actions a = new Actions(driver);
	a.dragAndDrop(source, target).perform();
	Thread.sleep(3000);
	driver.close();
	}

}
