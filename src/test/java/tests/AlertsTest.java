package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.baselibrary;
import pages.AlertsPage;

public class AlertsTest extends baselibrary {
	
	AlertsPage ob ;  
	@BeforeTest
	public void launchUrl(String browserName)
	{
		launchUrl("chrome");
		ob = new AlertsPage();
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
	public void  Clickonalerts()
	{
		ob. Clickonalerts();
	}
	@Test(priority = 5)
	public void  Clickonalertclickme()
	{
		ob. Clickonalertclickme();
	}
	
	@Test(priority = 6)
	public void  Clickonalertclickmewait5sec()
	{
		ob. Clickonalertclickmewait5sec();
	}
	@Test(priority = 7)
	public void  Clickonalertclickmeconfirmbox()
	{
		ob. Clickonalertclickmeconfirmbox();
	}
	@Test(priority = 8)
	public void  Clickonalertclickmepromptbox()
	{
		ob. Clickonalertclickmepromptbox();
	}

}
