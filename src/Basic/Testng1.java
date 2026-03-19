package Basic;
import org.testng.Reporter;
import org.testng.annotations.Test;
public class Testng1 
{
	@Test
	public void Demo()
	{
		Reporter.log("hello java",true);
		Reporter.log("hello selenium",false);
	}
}
