package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Months {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://services1.passportindia.gov.in/psp");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//button[@class=\"btn-close\"]")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("(//button[@value=\"Login\"])[1]")).click();
	Thread.sleep(3000);
	WebElement radio = driver.findElement(By.xpath("//input[@type='radio']"));
	radio.click();
	Thread.sleep(3000);
	

	}

}
