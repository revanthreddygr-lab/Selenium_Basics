package Basic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebookpom1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		Facebookpom a = new Facebookpom(driver);
		a.usernametextbox("reddygrrevanth@gmail.com");
		a.passwordtextbox("Nani@2005");
		a.loginbutton();
		
	
	}

}
