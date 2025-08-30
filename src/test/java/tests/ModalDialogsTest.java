package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.baselibrary;
import pages.ModalDialogsPage;


public class ModalDialogsTest extends baselibrary {
	
	ModalDialogsPage ob ;  
	@BeforeTest
	public void launchUrl()
	{
		launchUrl();
		ob = new ModalDialogsPage();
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
	
	@Test(priority = 2)
	public void  Clickonalertframewindow()
	{
		ob.Clickonalertframewindow ();
	}
	@Test(priority = 2)
	public void  Clickonsmallmodal()
	{
		ob. Clickonsmallmodal();
	}
	@Test(priority = 2)
	public void  Clickonsmallmodaltext()
	{
		ob. Clickonsmallmodaltext();
	}
	@Test(priority = 2)
	public void  Clickonsmallmodalclose()
	{
		ob. Clickonsmallmodalclose();
	}
	@Test(priority = 2)
	public void  Clickonlargemodal()
	{
		ob. Clickonlargemodal();
	}
	@Test(priority = 2)
	public void  Clickonlargemodaltext()
	{
		ob. Clickonlargemodaltext();
	}
	@Test(priority = 2)
	public void  Clickonlargemodalclose()
	{
		ob. Clickonlargemodalclose();
	}
	
	

}
