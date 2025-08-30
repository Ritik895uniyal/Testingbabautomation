/* INCOMPLETE CLASS,LOCATOR MAI ERROR HAI 
 * # JAB BHI dropdown maiSELECTOR TAG ho usko handle karne k liye  selenium mai  select class ko banaya gaya hai selector ko handle karne k  liye.
 * **/
package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.baselibrary;

public class ModalDialogsPage extends baselibrary {
	
	public ModalDialogsPage()  

	{
		
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath="//button[@class=\"btn btn-block p-0 text-left mr-5\"]")
	private WebElement alertframewindow;
	@FindBy(xpath="//a[@href=\"#tab_15\"]")
	private WebElement modaldialogs;
	@FindBy(xpath="//button[@type=\"button\"and@fdprocessedid=\"c643mp\"]")
	private WebElement smallmodal;
	@FindBy(xpath="//div[normalize-space(text())='This is a small modal. It has very less content']")
	private WebElement smallmodaltext;
	@FindBy(xpath= "(//div[@class=\"modal-footer\"]//button[@type=\"button\"])[2]")
	private WebElement smallmodalclose;
	@FindBy(xpath= "(// h5[(text())='Small Modal']//parent::div//following-sibling::div/button")
	private WebElement largemodal;
	@FindBy(xpath= "//b[ normalize-space(text())='This is a Large modal.']")
	private WebElement largemodaltext;	
	@FindBy(xpath= "(//h5[text()='Large Modal']//parent::div//following-sibling::div/button")
	private WebElement largemodalclose;	
    	
	
	public void clickonclose()throws InterruptedException
	{
		 clickonclose.click();
	}
	
	public void Clickonpractice()
	{   
		practice.click();
		
	}
	public void Clickonalertframewindow()
	{   
		alertframewindow.click();
		
	}
	
	public void Clickonsmallmodal()
	{   
		smallmodal.click();
		
	}
	
	public void Clickonsmallmodaltext()
	{   
		smallmodaltext.click();
		
	}
	public void Clickonlargemodal()
	{   
		largemodal.click();
		
	}
	public void Clickonsmallmodalclose()
	{   
		smallmodaltext.click();
		
	}
	public void Clickonlargemodaltext()
	{   
		largemodaltext.click();
		
	}
	public void Clickonlargemodalclose()
	{   
		largemodalclose.click();
		
	}

}
