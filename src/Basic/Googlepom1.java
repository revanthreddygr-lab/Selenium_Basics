package Basic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Googlepom1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		Googlepom a = new Googlepom(driver);
		a.usernametextbox("reddygrrevanth@gmail.com");
		a.passwordtextbox("Nani@2005");
		a.loginbutton();
		
		
	}

}
