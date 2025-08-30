/* # driver.switchTo().frame(frame); // frame mai enter ka liye use hota hai 
 * # driver.switchTo().defaultContent();// frame se bahar nikalne k liye 
# ab agar verify karna hai to kaise karenge? kyuke ab browser mai hai dono expected or actual hai
to ham (propertyfile)mai interface banaya  or data read karenge jo hamhe checkbox select karne mai dekhe
  #validate k liye  pehle ek[ testdata] se=(file banaoge)(config.properties)  mai store karenge 
                                                                                   # (actual) browser se allocate karenge  
                                                                                   #  Fir verify karenge 
                                                                                   
                                                                                    *
                                                                                    */
package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import baselibrary.baselibrary;

public class checkboxpage  extends  baselibrary {
	
	public checkboxpage()  

	{
		
		PageFactory.initElements(driver,this);
	}
	
	 
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath= "//button[@data-target=\"#elements\"]")
	private WebElement  element ;
	@FindBy(xpath= "// a[text()='check box']")
	private WebElement checkbox  ;
	@FindBy(xpath="//iframe[@src=\"Checkbox.html\"]")
	private WebElement frame;
	@FindBy(xpath="//input[@id=\"myCheck\"]")
	private WebElement mobilecheckbox ;
	@FindBy (xpath="//h6[@ id=\"text\"]")
	private WebElement mobiletext;
	@FindBy (xpath="//input[@id=\"mylaptop\"]")
	private WebElement Laptopcheckbox;
	@FindBy (xpath="//h6[@ id=\"text1\"]")
	private WebElement Laptoptext;
	@FindBy(xpath="//input[@id=\"mydesktop\"] ")
	private WebElement Desktopcheckbox;
	@FindBy(xpath="//h6[@id=\"text2\"]")
	private WebElement Desktoptext;
	
	public void clickonclose() throws InterruptedException
	{   
		waitforclick(clickonclose);  
	    //clickonclose.click();                                 //jaha jaha click karana hai waha ek line likhne hoge esse acha method mai likh do direct implement kardo time bachega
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
	public void Clickoncheckbox()
	{    
		waitforclick(checkbox);
		// checkbox.click();
		
	}
	public void clickonmobilecheckbox ()
	
	{   
		driver.switchTo().frame(frame);     // frame mai enter ka liye use hota hai 
		mobilecheckbox .click();
		String expected = getReadData("Mobile");
		String actual = mobiletext.getText();  // text nikalna k liye 
		 Assert.assertEquals(expected,actual);
		 System.out.println("validation completed");
		
		
	}
	public void Clickonlaptopcheckbox() // check it 
	{ 
		Laptopcheckbox.click();
	    String expected = getReadData("Laptop");
		String actual =  Laptoptext.getText();  // text nikalna k liye 
		 Assert.assertEquals(expected,actual);
		 System.out.println("validation completed");
		
	}
	
	public void clickonDesktop()
	{
		Desktopcheckbox.click();
		String expected = getReadData("Desktop");
		String actual =  Desktoptext.getText();
		Assert.assertEquals(expected,actual);
		 System.out.println("validation completed");
		 driver.switchTo().defaultContent();   // frame se bahar aane k liye 
	}
	
	
	
	
	}

	
	

	
