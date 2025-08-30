/* all passes 
 * #interview question build or perform mai kya difference hai
   * #  build use hota hai jab ek sath 2 action perform karna ho like(menu)
   * # .build().perform(); = se ham single action bhi perform kar lete hai.
   * 
   *  <parameter name = "browserName"  value = "chrome"> </parameter>
   * 
   
  
   
   */

package tests;

import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import baselibrary.baselibrary;
import pages.MenuPage;

public class Menutest extends baselibrary {
       MenuPage ob;
  @BeforeTest
  
  public void launchurl()
  {
	  launchUrl("chrome"); 
	  ob= new MenuPage();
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
	public void  Clickonwidgets()
	{
		ob. Clickonwidgets();
	}
	@Test(priority = 4)
	public void  Clickonmenu()
	{
		ob. Clickonmenu();
	}
	@Test(priority = 5)
	public void  Clickonservices()
	{
		ob. holdonservices();
	}
	@Test(priority = 6)
	public void  Clickonwebdevelopment()
	{
		ob. Clickonwebdevelopment();
	}
	@Test(priority = 7)
	public void  Clickonwebsitedesign()
	{
		ob. Clickonwebsitedesign();
	}
	@Test(priority = 8)
	
	public void  clickongettooltipmessage()
	{
		ob. gettooltipmessage();
	}
	
  
	 
	
	

}
