/* ONLY 3 TESTCASES WILL RUN */
package tests;

import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import baselibrary.baselibrary;
import pages.ButtonsPage;


public class ButtonsTest extends baselibrary {
	
	 ButtonsPage ob ;  
	 @BeforeTest
	 // @Parameters("browserName")
	  public void launchurl()
	  {
		  launchUrl("chrome");
			ob = new  ButtonsPage();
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
		public void Clickonelement()
		
		{
			ob.Clickonelement();
		}
		
		public void clickonbutton() 
		{
			ob.Clickonbutton();
		}
		@Test(priority = 4)
		public void clickondoubleclick()
		
		{   
			ob.Clickondoubleclick();
		}
		@Test(priority = 5)
		public void clickonrightclick()
		
		{   
			ob.Clickonrightclick();
		}
		@Test(priority = 6)
		public void clickonclickme()
		
		{   
			ob. Clickonclickme();
		}

}
