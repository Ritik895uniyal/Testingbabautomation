/*
 *# hamhe sabse pehle = links mai click karana hai ,fir newtab khulega ,fir hamhe wapas tab mai ajana hai 
 *#= hamne link automate kiya,fir demopagelink automate kiya,fir KABHI-KABHI( newtab nhe khulta) to hamne jo aaya newtab khulne k jagah usse automate kiya  waitforclick( advanced);
  waitforclick( proceedlink); fir newtab ayega usme (closetoclick) karna hai but kabhi kabhi essa hota hai (newtab)khul jata hai direct to ham if condition lagaynge [if(advanced.isDisplayed())]
  agar (newtab) nhe khula tab to ye condition chalynge (AGAR NEWTAB KHUL GAYA )to  waitforclick(clickonclose); chal jayega.
  #= public void getmultipleTabHandle(int index); // hamne( parameter) esliye liya hai kyuke multipletab hai  to ham index no. denge jes bhi (TAB) mai jana hai.jaise(1st Tab ek index mai,2nd Tab dusre index mai.
  hamne (baselibrary) mai banaya hai method  fir usme Set<String> set = driver.getWindowHandles(); // windowshandle karta hai or return karta hai (set of strings).
  ArrayList<String>listofHandle = new ArrayList<String>(set);//store to kar liya hai ab nikalna bhi to hai.Esma get method kam nhe karega esliye ham convert kar denge (arraylist)mai or uske andar set pass kardo
  driver.switchTo().window(listofHandle.get(index)); // nikalna hai to get method hai index no. dal denge or switchTo().window use karenge
	
		
 * */
package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.baselibrary;

public class Linkspage extends baselibrary{
	
	public Linkspage()  {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath= "//button[@data-target=\"#elements\"]")
	private WebElement  element ;
	@FindBy(xpath= "//a[@href=\"#tab_6\"]")
	private WebElement  links ;
	@FindBy(xpath= "//a[@href=\"index.html\" and @ target=\"_blank\"]")
	private WebElement  demopagelink ;
	@FindBy(xpath="//button[@id=\"details-button\"]")
	private WebElement advanced  ;
	@FindBy(xpath="//a[@id=\"proceed-link\"]")
	private WebElement proceedlink  ;
	
	public void clickonclose() throws InterruptedException
	{   
//		if(advanced.isDisplayed())
//		  {
//			waitforclick( advanced);
//			waitforclick( proceedlink);
//		  }
		   Thread.sleep(2000);
		   waitforclick(clickonclose);
		  
	}
	
	public void Clickonpractice()
	{   
		practice.click();
		
		
	}
	public void Clickonelement()
	{   
		 element.click();
		
		
	}
	public void Clickonlinks()
	{   
		links.click();
		
		
	}
	public void Clickondemopage()
	{   
		demopagelink.click();
		
	}
//	public void proceedtolink()
//	{   
//		if(advanced.isDisplayed())
//	  {
//		waitforclick( advanced);
//		waitforclick( proceedlink);
//	  }
		
 //   }
	public void clickonclosenewtab() throws InterruptedException
	{   
		getmultipleTabHandle(1);
//		if(advanced.isDisplayed())
//		  {
//			waitforclick( advanced);
//			waitforclick( proceedlink);
//		  }
		  
		  waitforclick(clickonclose);      //jaha jaha click karana hai waha ek line likhne hoge esse acha method mai likh do direct implement kardo time bachega
		  getmultipleTabHandle(0);
	}
	
		
	}


