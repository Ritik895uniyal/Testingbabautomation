/* # hamhe (upload) karna hai pr seliunm se ham chromebrowser browser h inspect kar sakte hai or jab ham upload karte hai file to wo windows popup hai or wo ham inspect nhe kar sakte 
 * 1step = jes file ko upload karna hai usse pehle apne project mai lekar ajao  or copy kardo .
 * 2step =  fir paste kardo (jaise ham manually karte hai file select karte hai or jaha cursar hota hai filename(waha paste karte hai )same karna hai coding se.
 * 3step = enter click karna hai (manually ham open mai click karte hai )keyboard se enter click karte hai .
 * # jab ham copy paste karte hai to wo kahe to temporary  save karta hoga wo ( temp.) save karta hai (clickboard) mai to ham direct usme h bhej denge.
   #Toolkit.getDefaultToolkit().getSystemClipboard(); = ye tumhe dega clickboard activate karke (uska type kya hai clickboard h hai 
   # interview mai puchte hai upload kiya hai to keska use kiya hai = robot . 
 */

package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import baselibrary.baselibrary;

public class UploadPages extends baselibrary{
	String filepath = "C:\\Users\\91895\\eclipse-workspace\\Testingbabautomation\\testData\\config.properties";
	public UploadPages() 
	{
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath= "//button[@data-target=\"#elements\"]")
	private WebElement  element;
	@FindBy(xpath="//a[@href=\"#tab_8\"]")
	private WebElement uploadbutton;
	@FindBy (xpath="//input[@id=\"File1\"]")
	private WebElement choosefile; 
	
	public void clickonclose() throws InterruptedException
	{   Thread.sleep(2000);
	   waitforclick( clickonclose);
	} 
	
	public void Clickonpractice()
	{ 
		practice.click();
		
	}
	public void Clickonelement()
	{ 
		element.click();
	}
	public void Clickonuploadbutton()
	{ 
	  // waitforclick( uploadbutton);
	   normalclickElement(uploadbutton);
	}
	public void Clickonchoosefile() throws InterruptedException
	{ 
	   //waitforclick( choosefile);
		Thread.sleep(2000);
	   normalclickElement( choosefile);
	   
	}
	public void uploadfiles()
	{ 
	   uploadfile(filepath);
	}

}
