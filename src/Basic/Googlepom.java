package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Googlepom {
	@FindBy(id="Email")
	private WebElement usernametb;
	
	@FindBy(id="Password")
	private WebElement passwordtb;
	
	@FindBy(xpath="//input[@value=\"Log in\"]")
	private WebElement loginbtn;
	
	public Googlepom (WebDriver driver)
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