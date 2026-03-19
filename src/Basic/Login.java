package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.linkText("Log in")).click();
	driver.findElement(By.id("Email")).sendKeys("reddygrrevanth@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("Nani@2005");
	driver.findElement(By.cssSelector("input[class='button-1 login-button']")).click();
	String actualtitle = driver.getTitle();
	System.out.println(actualtitle);
	if(actualtitle.equals("Demo Web Shop"))
	{
		System.out.println(true);
	}
	else
	{
		System.out.println(false);
	}
	driver.findElement(By.linkText("Log out")).click();
	driver.close();
	}

}
