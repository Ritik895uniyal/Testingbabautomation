package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.SelectMenuPage;
import baselibrary.baselibrary;

public class SelectMenuTest extends baselibrary {

	SelectMenuPage ob;

	 @BeforeTest
	  @Parameters("browserName")
	  public void launchurl(String browserName)
	  {
		  launchUrl(browserName);
		ob = new SelectMenuPage();
	}

	@Test(priority = 1)
	public void clickonclose() throws InterruptedException {
		ob.clickonclose();
	}

	@Test(priority = 2)
	public void Clickonpractice() {
		ob.Clickonpractice();
	}

	@Test(priority = 3)
	public void Clickonwidgets() {
		ob.Clickonwidgets();
	}

	@Test(priority = 4)
	public void Clickonselectmenu() {
		ob.Clickonselectmenu();
	}

	@Test(priority = 5)
	public void Clickonselectoption() {
		ob.Clickonselectoption();
	}

}
