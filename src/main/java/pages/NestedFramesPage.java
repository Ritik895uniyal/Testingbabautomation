/* #nestedframes kar rahe hai pehle clickonclose;practice;,alertframewindow;, nestedframes; locate kra
 * # fir (clickonnestedclickhere;)mai click karna hai pr wo nested frame k andar hai to ham (frame1,frame2,frame3)ko locate kiya
 * #fir (clickonnestedclickhere;mai click kiya ab frame se bahar aana hai ,pehle ham driver.switchTo().defaultContent(); use karte tha , but ham nested frame hai hai esliye ham pehle frame3 se frame2 mai ayenge or fir frame2 se frame1 mai ayenge driver.switchTo().parentFrame(); 2baar chalaya 
 * #fir ab frame1 se (frame se bahar aane k liye  driver.switchTo().defaultContent(); use kiya hamne esse ko nested loop bolte hai.
 * */
package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import baselibrary.baselibrary;

public class NestedFramesPage extends baselibrary{
	
	public NestedFramesPage()  

	{
		
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath="//button[@class=\"btn btn-block p-0 text-left mr-5\"]")
	private WebElement alertframewindow;
	@FindBy (xpath="//a[@href=\"#tab_14\"]")
	private  WebElement nestedframes;
	@FindBy (xpath="//a[@href=\"text1.html\"]")
	private WebElement clickonnestedclickhere;
	@FindBy (xpath="//iframe[@src=\"target1.html\"]")
	private WebElement frame1;
	@FindBy (xpath="//iframe[@src=\"text.html\"]")
	private WebElement frame2;
	@FindBy (xpath="//iframe[@src=\"example.html\"]")
	private WebElement frame3;
	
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
	public void  Clickonnestedframes()
	{   
		 nestedframes.click();
		
	}
	
	public void clickonclickhere()
	{   
		clickonnestedclickhere.click();
		driver.switchTo().frame(frame1);
		driver.switchTo().frame(frame2);
		driver.switchTo().frame(frame3);
		clickonnestedclickhere.click();
		driver.switchTo().parentFrame();
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
    }
	
	
	
	
	
	
	
	
	
	
	

}
