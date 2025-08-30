/* Hamne alerts karna hai 
 * # same process ,fir alerts ko allocate kiya ,
 * #fir clickme ko allocate kiya click kiya fir alert aya (ok) pr click karne k liye hamare pass function hai driver.switchTo().alert().accept();  
 * # fir alertclickmewait5sec;click kiya fir hamne pehle h method banaya hai waitforalert();ess se alert will appear after5sec driver.switchTo().alert().accept();ok mai click karne k liye.
 * # fir agar cancel karna hai to driver.switchTo().alert().dismiss();
 * # fir hamne driver.switchTo().alert().sendKeys("ritik");driver.switchTo().alert().accept(); agar text karna or ok click karna .
 * */
package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.baselibrary;

public class AlertsPage extends baselibrary {
	
	public AlertsPage()  

	{
		
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath="//button[@class=\"btn btn-block p-0 text-left mr-5\"]")
	private WebElement alertframewindow;
	@FindBy(xpath="//a[@href=\"#tab_12\"]")
	private WebElement alerts;
	@FindBy(xpath="//button[@onclick=\"myalert()\"]")
	private WebElement alertclickme;
	@FindBy(xpath="//button[@onclick=\"aftersec5()\"]")
	private WebElement alertclickmewait5sec;
	@FindBy(xpath="//button[@onclick=\"myconfirm()\"]")
	private WebElement alertclickmeconfirmbox;
	@FindBy(xpath="//button[@onclick=\"myprompt()\"]")
	private WebElement alertclickmepromptbox;
	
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
	
	public void Clickonalerts()
	{   
		alerts.click();
		
	}
	public void Clickonalertclickme()
	{   
		alertclickme.click();
		driver.switchTo().alert().accept();  // direct method hai alert ka liye jab (ok) mai click karna ho to  [accept();] 
	}
	public void Clickonalertclickmewait5sec()
	{   
		alertclickmewait5sec.click();
		waitforalert();  // (waitutility) mai jo  method bana  hai call kiya hai .
		driver.switchTo().alert().accept();
	}
	public void Clickonalertclickmeconfirmbox()
	{   
		alertclickmeconfirmbox.click();
		driver.switchTo().alert().dismiss(); // direct method hai alert ka liye jab (ok) mai click karna ho to  [dismiss();] 
	}
	public void Clickonalertclickmepromptbox()
	{   
		alertclickmepromptbox.click();
		driver.switchTo().alert().sendKeys("ritik");
		driver.switchTo().alert().accept();
	}
	
	
	
}
