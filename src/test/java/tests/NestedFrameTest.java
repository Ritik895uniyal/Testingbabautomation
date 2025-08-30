package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.NestedFramesPage;

public class NestedFrameTest {
	
	NestedFramesPage ob ;  
	 @BeforeTest
	  @Parameters("browserName")
	  public void launchurl(String browserName)
	  {
		  launchurl(browserName);
		ob = new NestedFramesPage();
	}
	
	@Test(priority = 1)
	public void clickonclose() throws InterruptedException
	{
		ob.clickonclose();;
	}
	@Test(priority = 2)
	public void  Clickonpractice()
	{
		ob. Clickonpractice();
	}
	@Test(priority = 3)
	public void  Clickonalertframewindow()
	{
		ob. Clickonalertframewindow();
	}
	@Test(priority = 4)
	public void   Clickonnestedframes()
	{
	
		ob. Clickonnestedframes();
	}
	@Test(priority = 5)
	public void  clickonclickhere()
	{
		ob. clickonclickhere();
	}

}
