/*# setTimeout(()=> {debugger;},5000) , allow pasting
 * #SelectMenuDroupdown = we have direct option available hai selenium mai.pr jiska droupdown tag (select) hoga wahe chalega uske alawa nhe chlega.
 *  */
package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.baselibrary;

public class SelectMenuPage extends baselibrary{
	public SelectMenuPage()  

	{
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath= "//button[@data-target=\"#widget\"] ")
	private WebElement  widgets;
	@FindBy(xpath= "//a[@href=\"#tab_24\"]")
	private WebElement  selectmenu;
	@FindBy(xpath="//label[text()=\"Select Value\"]/../select")
	private WebElement selectoption;
	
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
	public void Clickonselectmenu()
	{   
		waitforclick(selectmenu);
		
	}
	public void Clickonselectoption()
	{   
		waitforclick(selectoption);
		
	}
	
	

}
