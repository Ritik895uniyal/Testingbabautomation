// ALL PASSES 
package tests;

import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import baselibrary.baselibrary;
import pages.RadioButtonPage;



public class RadioButtonTest extends baselibrary {
	
	RadioButtonPage ob ;  
	 @BeforeTest
	 // @Parameters("browserName")
	  public void launchurl()
	  {
		  launchUrl("chrome");
		ob = new RadioButtonPage();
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
	public void Clickonradiobutton()
	{
		ob.Clickonradiobutton();
	}
	@Test(priority = 5)
	public void Clickonyes() throws InterruptedException
	{
		ob.Clickonyes();
		
	}
	
	@Test(priority = 6)
	public void Clickonimpressive() throws InterruptedException
	{
		ob.Clickonimpressive();
	}
	
	@Test(priority = 7)
	public void Clickonno() throws InterruptedException
	{
		ob.Clickonno();
	}
	

}
