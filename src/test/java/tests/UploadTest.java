// ALL PASSED
package tests;

import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import baselibrary.baselibrary;
import pages.UploadPages;



public class UploadTest extends baselibrary{
	UploadPages ob ;  
	 @BeforeTest
	 // @Parameters("browserName")
	  public void launchurl()
	  {
		  launchUrl("chrome");
		ob = new UploadPages();
	}
	
	@Test(priority = 1)
	public void clickonclose() throws InterruptedException
	{    
         ob.clickonclose();

	}
	@Test(priority = 2)
	public void  Clickonpractice()
	{
		ob. Clickonpractice();
	}
	@Test(priority = 3)
	public void Clickonelement()
	{
		ob.Clickonelement();
	}
	@Test(priority = 4)
	public void Clickonuploadbutton()
	{
		ob.Clickonuploadbutton();
	}
	@Test(priority = 5)
	public void Clickonchoosefile() throws InterruptedException
	{
		ob.Clickonchoosefile();
	}
	@Test(priority = 6)
	public void uploadfiles()
	{
		ob.uploadfiles();
	}

}
