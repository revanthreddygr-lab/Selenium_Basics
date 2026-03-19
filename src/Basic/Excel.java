package Basic;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Excel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	
		FileInputStream file =new FileInputStream("./data.xlsx");
		Workbook wob = WorkbookFactory.create(file);
		String url = wob.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		String user = wob.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		String psw = wob.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("Email")).sendKeys(user);
		driver.findElement(By.id("Password")).sendKeys(psw);
		driver.findElement(By.xpath("//input[@value=\"Log in\"]")).click();
		driver.findElement(By.linkText("Log out")).click();
		driver.close();
				
	}

}
