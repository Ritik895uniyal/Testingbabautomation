package tests;

import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import baselibrary.baselibrary;
import pages.WebTablePage;

public class WebTableTest extends baselibrary {
	
	 WebTablePage ob ;  
	 @BeforeTest
	  //@Parameters("browserName")
	  public void launchurl()
	  {
		  launchUrl("chrome");
			ob = new  WebTablePage();
	  }
	
	@Test(priority = 1)
	public void clickonclose() throws InterruptedException
	{
		ob.clickonClose(); 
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
	public void Clickonwebtable()
	{ 
		ob .Clickonwebtable(); 
	}
	@Test(priority = 5)
	public void fillDetails() throws InterruptedException
	{
		ob.fillDetails();
	}
	@Test(priority = 6)
	public void update() throws InterruptedException
	{
		ob.update();
	}

}
