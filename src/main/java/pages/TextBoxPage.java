/*   All passed . 
 *  #  validation = karna hai to ham (list) use karenge(multiple value ko store karne ka liye )kyuke( 8 value 4 expected 4 actual)hai to maine excel se data liya or store kar liya fillDetails() mai.
 *  # validation k liye 2 list banaye (1.actual) k liye or  (1.expected) k liye ( List<String> expected = new ArrayList<String>();)  (List<String> actual = new ArrayList<String>();)
 *  # fir ek loop lagaya (excel) se data get karne k liye or (expected) mai  save kar liya . 
 *  # fir ek loop lagaya (browser) se data (get) karne k liye or (actual) mai save kar diya but actual data ka pehle (xpath) nikala browser se or [list] mai dal diya .
 *  # fir jo (Xpath) locate kiya hai  usme [name = ritik email= ritik@gmail etc] pr hamhe compare karna hai sirf  [ritik , ritik@gmail] esliye jab lagaynge to (odd) ko h (actual) mai (add) karega.(1,3,5) etc
	# validation = known as (assertion)in automation . sassert.assertEquals(expected.get(i), actual.get(i)); = softassert =it is also called verify it can done by using class Softassert. 
 
	
	
 * */
package pages;


import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import baselibrary.baselibrary;

public class TextBoxPage extends  baselibrary {
	String path = "C:\\Users\\91895\\eclipse-workspace\\Testingbabautomation\\testData\\testData.xlsx";
	
	public TextBoxPage() 
	{
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath= "//button[@data-target=\"#elements\"]")
	private WebElement  element;
	@FindBy(xpath= "//a[text()=\"text box\"]")
	private WebElement  textbox;
	@FindBy(xpath= "//input[@ id=\"fullname1\"]")
	private WebElement fullname  ;
	@FindBy(xpath= "//input[@id=\"fullemail1\"]")
	private WebElement email ;
	@FindBy(xpath="//textarea[@id=\"fulladdresh1\"]")
	private WebElement cadd ;
	@FindBy(xpath= "//textarea[@id=\"paddresh1\" ]")
	private WebElement padd  ;
	@FindBy(xpath= "//input[@class=\"btn btn-success\"]")
	private WebElement submit  ;
	@FindBy(xpath= "//div[@class=\"col-md-6 mt-5\"]/label")
	private List<WebElement>list;     // browser se xpath liya  [list] mai dala kyuke more than one hai.
	
	
	public void clickonclose() throws InterruptedException
	{   Thread.sleep(2000);
	    clickonclose.click();
	}
	
	public void Clickonpractice()
	{ 
		
		waitforclick(practice);
		
	}
	public void Clickonelement()
	{ 
		
		waitforclick(element);
	}
	public void  ClickonTextbox()
	{ 
		
		waitforclick(textbox);
		
	}
	public void fillDetails()     // read from excel
	{   
		waitforVisibility(fullname,getReadData(0, 1, 0,path));
		      //fullname.sendKeys(getReadData(0, 1, 0,path));   // (waitforvisibility) lagaynge pr har ek k  liye lagaynge to ye time consuming hai esliye directmethod mai likh do(baselibrary) mai.  
		waitforVisibility(email,getReadData(0, 1, 1,path));
		    //email.sendKeys (getReadData(0, 1, 1,path));
		waitforVisibility(cadd,getReadData(0, 1, 2,path));
		   //cadd.sendKeys (getReadData(0, 1, 2,path));
		waitforVisibility(padd,getReadData(0, 1, 3,path));
		  //padd.sendKeys (getReadData(0, 1, 3,path));
		submit.click() ;
	}
	
	public void validation()
	{
	 List<String> expected = new ArrayList<String>();
	 List<String> actual = new ArrayList<String>();
	 SoftAssert sassert = new  SoftAssert();
	 
	 for(int i=0;i<4;i++)                                                         // excel se data liya uska loop hai
	 { 
		 expected.add(getReadData(0, 1, i,path)); 
	 }
	 
	 for(int i=1;i<list.size();i=i+2)                                              // browser se data k liye jo list mai store hai
	 { 
		 actual.add(list.get(i).getText());                                         //  loop laga hai (int) mai pr hamhe chahiye hai (text) mai esliye getText() usse kiya hai.
	 }
	 for(int i=0;i< expected.size();i++)                                              // value nikalne k liye  
	 {
		 sassert.assertEquals(expected.get(i), actual.get(i));                          // comparing expected vs actual 
	 }
	 System.out.println("validation done successfully");
	     sassert.assertAll();                                                           // end mai likhna jarure hota hai soft assert mai , kyuke  nhe likha to failed ko bhi pass dekha dega 
	}
	
	
	
	
	
	
	
	
	
	
	/*public void fillDetails() // manually data dalna 
	{ 
		fullname.sendKeys("aman");
		email.sendKeys("aman@gmail.com");
		cadd.sendKeys("new delhi");
		padd.sendKeys("noida sector 62");
		submit.click();
		
	}*/
	
	
	}
