package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.baselibrary;

public class RadioButtonPage extends baselibrary  {
	
	public  RadioButtonPage()  

	{
		
		PageFactory.initElements(driver,this);
	}
	
	 
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath= "//button[@data-target=\"#elements\"]")
	private WebElement  element ;
	@FindBy(xpath= "//a[@href=\"#tab_3\"]")
	private WebElement radiobutton;
	@FindBy(xpath= "//input[@class=\"form-check-input\"]")
	private WebElement yes;
	@FindBy(xpath="//p[text()='You have selected yes']")
	private WebElement yestext;
	@FindBy(xpath="//input[@id=\"impressive\"]")
     private WebElement impressive;
	@FindBy(xpath="//p[text()='You have selected impressive']  ")
	private WebElement impressivetext;
	@FindBy(xpath="//input[@type=\"radio\" and @id=\"no\" ]")
	private WebElement no;
	@FindBy(xpath="//p[text()='You have selected no']")
	private WebElement notext;
	
	
	
	
	public void clickonclose() throws InterruptedException
	{   
		waitforclick(clickonclose);  
	                                    
	}
	
	public void Clickonpractice()
	{   
		waitforclick(practice);
		
		
	}
	public void Clickonelement()
	{   
		waitforclick(element);
		
		
	}
	public void Clickonradiobutton()
	{   
		waitforclick(radiobutton);
		
	}
	public void Clickonyes() throws InterruptedException
	{    
		waitforclick( yes);
		Thread.sleep(2000);
		String actual = yestext.getText();
		String expected = getReadData("yes");
		Assert.assertEquals(expected,actual);
		
		
		
	}
	
	public void Clickonimpressive() throws InterruptedException
	{   
		waitforclick( impressive);
		Thread.sleep(2000);
		String actual = impressivetext.getText();
		String expected = getReadData("impressive");
		Assert.assertEquals(expected,actual);
		
		
	}
	
	public void Clickonno() throws InterruptedException
	{   
		waitforclick(no);
		Thread.sleep(2000);
		String actual = notext.getText();
		String expected = getReadData("no");
		Assert.assertEquals(expected,actual);
		System.out.println("validation completed");
		
		
	}
	
	

}
