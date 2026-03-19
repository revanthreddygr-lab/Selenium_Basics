package Basic;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggest {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.ebay.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebElement bar = driver.findElement(By.id("gh-ac"));
	bar.click();
	bar.sendKeys("dress");
	Thread.sleep(3000);
	List<WebElement> Ebay = driver.findElements(By.xpath("//li[@data-type=\"s\"]"));
	System.out.println(Ebay.size());
	 for(WebElement a : Ebay)
	 {
		 System.out.println(a.getText());
	 }
	 driver.close();
	}

}
