/* LAPTOPCHECKBOX = NO CODE ERROR ,ERROR IN CONFIG.PROPERTIES FILE
 * 
 *  #. no such element exception =  
 * #= jab bhi error aaye  0= pehle report dekho kya error hai  
 *                        1= pehle xpath check karna
 *                        2= uske baad check karna wo frame mai to nhe hai 
 *  # propery file mai or excel mai kya difference hai =  # excel mai data row column ka hota hai or jab data complex ho we use excel 
                                                         #   propery file mai  simple data hota hai (key value k pair mai )
                                                           */
package tests;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Parameters;

import baselibrary.baselibrary;
import pages.checkboxpage;

public class CheckBoxTest extends baselibrary{
	
	checkboxpage ob ;  
	 @BeforeTest
	//  @Parameters("browserName")
	  public void launchurl()
	  {
		  launchUrl("chrome");
		ob = new checkboxpage();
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
	public void Clickoncheckbox()
	{
		ob.Clickoncheckbox();
	}
    @Test(priority = 5)
	public void clickonmobilecheckbox()
	{
		ob.clickonmobilecheckbox();
	}
    @Test(priority = 6)
	public void Clickonlaptopcheckbox()
	{
		ob.Clickonlaptopcheckbox();
	}
 	@Test(priority = 7)
	public void clickonDesktop()
	{
		ob.clickonDesktop();
	}
	

}
