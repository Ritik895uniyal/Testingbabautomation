/* # String text = tooltip.getAttribute("title");  // tooltip = jaise ham (cross) mai jaate hai to (closemessage) khud likh kar aata hai 
 * mobilecheckbox .click();
		String expected = getReadData("mobile");
		String actual = mobiletext.getText();  // text nikalna k liye 
		 Assert.assertEquals(expected,actual);
		 System.out.println("validation completed"); */

package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import baselibrary.baselibrary;

public class MenuPage extends baselibrary {
	
	 
	public MenuPage()

	{
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath= "//button[@data-target=\"#widget\"] ")
	private WebElement  widgets;
	@FindBy(xpath="//a[@href=\"#tab_23\"]")
	private WebElement menu;
	@FindBy(xpath="//nav[@id=\"navbar\"] /ul/li[3]")
	private WebElement services;
	@FindBy(xpath="//a[text()=\"Web Development\"]")
	private WebElement webdevelopment;
	@FindBy(xpath="//a[text()=\"Website Design\"]")
	private WebElement websitedesign;
	@FindBy(xpath="//button[@title=\"you hovered over the button\"]")
	private WebElement tooltip;
	
	
	public void clickonclose()throws InterruptedException
	{
		 waitforclick(clickonclose);
	}
	public void Clickonpractice()
	{   
		
		waitforclick(practice);
		
	}
	
	public void Clickonwidgets()
	{   
		waitforclick(widgets);
		
	}
	public void Clickonmenu()
	{   
		waitforclick(menu);
		
	}
	public void holdonservices()
	{   
		waitforclick(services);
		
	}
	public void Clickonwebdevelopment()
	{   
		scrollToElement(webdevelopment);
		
	}
	public void Clickonwebsitedesign()
	{   
		scrollToElement(websitedesign);
		
	}
	public void gettooltipmessage() 
	{
	
	String expected = tooltip.getAttribute("title");
	String actual = getReadData("title");
	 Assert.assertEquals(expected,actual);
	 System.out.println("validation completed");
		
	}
	

}

