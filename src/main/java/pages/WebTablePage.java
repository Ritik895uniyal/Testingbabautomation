  /*# = public void update()=  esme hamne sirf ek k liye row ko allocate kiya tha (editname or editemail) but chala sabke liye kaise? kyuke hamne kam one by one karna hai or loop chl raha hai ,jab tak saare edit nhe ho jaate wo sabke liye chlega chahe 1 ho  ya  1000 ho.   
   * # ALL TESTCASES EXCECUTED*/
package pages;

import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import baselibrary.baselibrary;

public class WebTablePage extends baselibrary{
	String path = "C:\\Users\\91895\\eclipse-workspace\\Testingbabautomation\\testData\\excel2.xlsx";
	
	public WebTablePage ()  

	{
		
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	@FindBy(xpath= "//a[@href=\"newdemo.html\"]")
	private WebElement  practice;
	@FindBy(xpath= "//button[@data-target=\"#elements\"]")
	private WebElement  element ;
	@FindBy (xpath = "//a[@href=\"#tab_4\"]")
	private WebElement webtable;
	@FindBy (xpath = "//iframe[@src=\"Webtable.html\"]")
	private WebElement frame;
	@FindBy (xpath = "// input[@pattern=\"^[a-zA-Z][\\sa-zA-Z]{2,32}\"] ")
	private WebElement name;
	@FindBy (xpath = "//input[@name=\"email\"]")
	private WebElement email;
	@FindBy (xpath ="//button[@type=\"submit\"]")
	private WebElement save;
	@FindBy (xpath= "//button[text()=\"Edit\"]")
	private List <WebElement> edit;
	@FindBy (xpath = "//input[@name=\"edit_name\"]")
	private WebElement editName;
	@FindBy (xpath = "//input[@name=\"edit_email\"]")
	private WebElement editEmail;
	@FindBy (xpath="//button[text()='Update']")
	private WebElement update;
	
	
	
	public void clickonClose() throws InterruptedException
	{   
		Thread.sleep(2000);
	    clickonclose.click();
	}
	
	public void Clickonpractice()
	{ 
		practice.click();
		
	}
	public void Clickonelement()
	{ 
		element.click();
		
	}
	public void Clickonwebtable()
	{ 
		webtable.click();
		
	}
	public void fillDetails() throws InterruptedException  // loop lagaynge (row) mai ,kyuke( row) h ek essa part hai jo continously increase ho raha hai.
	
	{   
		Thread.sleep(5000);
		driver.switchTo().frame(frame);
		for(int i=0;i<2;i++)
		{
			Thread.sleep(5000);
		//name.sendKeys(getReadData(0,i,0,path));
		waitforVisibility(name,getReadData(0, 1, 0,path));
		waitforVisibility(email,getReadData(0, 1, 0,path));
		//email.sendKeys(getReadData(0,i,1,path));
		save.click();
		
	   }
		//driver.switchTo().defaultContent();
  }
	public void update() throws InterruptedException // first action = edit mai click karoge or wo padha hai list mai to ek 
	
	{   
		Thread.sleep(5000);
		int j=0;
		for(int i=0;i<edit.size();i++) // ek loop  2 different value k liye chalana hai;
		{
			edit.get(i).click();   // get esliye kra kyuke wo list mai hai to list se bahar nikala
			editName.clear();
			editName.sendKeys(getReadData(0, j, 0, path));
			editEmail.clear();
			editEmail.sendKeys(getReadData(0, j, 1, path));
			update.click();
	        j++;
		}
		driver.switchTo().defaultContent();
		
		
	}
	
	

}


