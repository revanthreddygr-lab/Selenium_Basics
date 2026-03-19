package Basic;
import org.testng.annotations.Test;
import org.testng.Reporter;

public class Testng2 {
	@Test(priority=0,enabled=false)
	public void calls()
	{
		Reporter.log("calls",true);
	}
	@Test(priority=1,invocationCount=5)
	public void settings()
	{
		Reporter.log("settings",true);
	}
	@Test(priority=-1)
	public void chats()
	{
		Reporter.log("chats",true);
	}


}
