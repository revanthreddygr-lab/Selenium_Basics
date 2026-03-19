package Basic;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pops4 {

	public static void main(String[] args) throws IOException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.naukri.com/registration/createAccount?othersrcp=22636");
	driver.findElement(By.xpath("(//h2)[2]")).click();
	driver.findElement(By.xpath("(//button)[1]")).click();
	Runtime.getRuntime().exec("E:\\Desktop\\AutoIT\\FileUpload.au4.exe");
	driver.close();
	
	}

}
