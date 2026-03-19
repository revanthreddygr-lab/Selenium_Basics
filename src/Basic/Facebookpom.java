package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Facebookpom {
	@FindBy(id="_R_1h6kqsqppb6amH1_")
	private WebElement usernametb;
	
	@FindBy(id="_R_1hmkqsqppb6amH1_")
	private WebElement passwordtb;
	
	@FindBy(xpath="(//div[@role='none'])[2]")
	private WebElement loginbtn;
	
	public Facebookpom (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void usernametextbox(String user)
	{
		usernametb.sendKeys(user);
	}
	public void passwordtextbox(String pass)
	{
		passwordtb.sendKeys(pass);
	}
	public void loginbutton()
	{
		loginbtn.click();
	}

	

}
