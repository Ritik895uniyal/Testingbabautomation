/* ALL PASSES */
 package tests;

import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import baselibrary.baselibrary;
import pages.Linkspage;


public class LinksTest extends baselibrary {
	
	Linkspage ob ;  
	 @BeforeTest
	 // @Parameters()
	  public void launchurl()
	  {
		  launchUrl("chrome");
		ob = new Linkspage();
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
	public void  Clickonlinks()
	{
		ob. Clickonlinks();
	}
	@Test(priority = 5)
	public void  Clickondemopage()
	{
		ob. Clickondemopage();
	}
//	@Test(priority = 6)
//	public void proceedtolink()
//	{
//		ob. proceedtolink();
//	}
	@Test(priority = 6)
	public void clickonclosenewtab() throws InterruptedException
	{
		ob.clickonclosenewtab();
	}
	

}
