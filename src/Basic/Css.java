package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Css {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/login");
	driver.findElement(By.cssSelector("input[autofocus='autofocus']")).sendKeys("reddygrrevanth@gmail.com");
	driver.findElement(By.cssSelector("input[class='password']")).sendKeys("Nani@2005");
	driver.findElement(By.cssSelector("input[class='button-1 login-button']")).click();
	Thread.sleep(3000);
	driver.findElement(By.linkText("Log out")).click();
	driver.getTitle();
	driver.close();
	
	}

}
