package Basic;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drag {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ebay.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement dd = driver.findElement(By.id("gh-cat"));
		Select s = new Select(dd);
		s.selectByIndex(3);
		Thread.sleep(2000);
		s.selectByValue("550");
		Thread.sleep(2000);
		s.selectByVisibleText("Books");
		Thread.sleep(2000);
		List<WebElement> a = s.getOptions();
		System.out.println(a.size());
		for(WebElement x : a)
		{
			System.out.println(x.getText());
		}
		driver.close();
	}

}
