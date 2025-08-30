/* jaise test scenerio mai hota hai new testcase stating from beginning 
 * url launch karna  , call krra 4ro method ko  clickonclose(),Clickonpractice();,Clickonelement(),ClickonTextbox()
 * THEN HAMNE ek 5 method banaya  fillDetails() or usme hamne details jo hamne textboxpage mai rakhe hai usse call kiya hai .
 * # = driver.close();= current browser close hota hai. esko ham baselibrary mai dalenge jisse sabka liye use ho jaaye.
	
 * 
 * 
 
 */


package tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Parameters;

import baselibrary.baselibrary;
import pages.TextBoxPage;

public class TextBoxTest extends baselibrary {
	TextBoxPage ob ;  
	 @BeforeTest
	
	  public void launchurl()
	  {
		 launchUrl("chrome"); 
		ob = new TextBoxPage();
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
	public void ClickonTextbox()
	{
		ob.ClickonTextbox();
	}
	@Test(priority = 5)
	public void fillDetails()
	{
		ob.fillDetails();
	}
	@Test(priority = 6)
	public void validation()
	{
		ob.validation();
	}
	
	
}
