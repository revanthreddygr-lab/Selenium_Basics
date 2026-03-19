package Basic;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.shoppersstack.com/");
	Thread.sleep(5000);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebElement Text = driver.findElement(By.className("welcomebar_welcomeBar__3WTVB"));
	System.out.println(Text.getText());
	driver.findElement(By.id("loginBtn")).click();
	Thread.sleep(3000);
	WebElement Loc = driver.findElement(By.id("Email"));
	int x = Loc.getLocation().getX();
	int y = Loc.getLocation().getY();
	System.out.println(x + " is the x coordinate");
	System.out.println(y + " is the x coordinate");
	int h = Loc.getSize().height;
	int w = Loc.getSize().width;
	System.out.println(h + " is the height ");
	System.out.println(w + " is the width ");
	@Nullable
	String att = Loc.getAttribute("name");
	System.out.println(att + " is the value of attribute");
	driver.close();
	}

}
