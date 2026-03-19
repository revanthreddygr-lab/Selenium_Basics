package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Nativepop {

	public static void main(String[] args) {
		ChromeOptions ch = new ChromeOptions();
		ch.addArguments("Start-maximized");
		ch.addArguments("disable-notifications");

		WebDriver driver = new ChromeDriver(ch);
	driver.get("https://www.irctc.co.in/nget/train-search");
	driver.close();
	
	
	}

}
