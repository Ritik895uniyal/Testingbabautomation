package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.baselibrary;

public class ButtonsPage extends baselibrary
{
	public ButtonsPage()  

	{
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath= "//button[@data-target=\"#elements\"]")
	private WebElement  element ;
	@FindBy (xpath= "//a[@href=\"#tab_5\"]")
	private WebElement  button ;
	@FindBy (xpath= "//button[@ondblclick=\"doubletext()\"]")
	private WebElement  doubleclick ;
	@FindBy (xpath= "//button[@oncontextmenu=\"righttext()\"]")
	private WebElement  rightclick ;
	@FindBy (xpath= "//button[@onclick=\"clicktext()\"]")
	private WebElement  clickme ;
	
	
	public void clickonclose() throws InterruptedException
	{   
		waitforclick(clickonclose);  
	    //clickonclose.click();     //jaha jaha click karana hai waha ek line likhne hoge esse acha method mai likh do direct implement kardo time bachega
	}
	
	public void Clickonpractice()
	{   
		waitforclick(practice);
		//practice.click();
		
	}
	public void Clickonelement()
	{   
		waitforclick(element);
		//element.click();
		
	}
	public void Clickonbutton()
	{   
		waitforclick(button);
		//element.click();
		
	}
	public void Clickondoubleclick()
	{   
		doubleclickElement(doubleclick);
		
		
	}
	public void Clickonrightclick()
	{   
		rightclickElement(rightclick);
		
		
		
	}
	public void Clickonclickme()
	{   
		normalclickElement(clickme);
		
		
	}

   }
