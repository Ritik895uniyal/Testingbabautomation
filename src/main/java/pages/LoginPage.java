/*  
     */
package pages;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;
import baselibrary.baselibrary;

public class LoginPage extends baselibrary {
	
	public LoginPage()
	{
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//button[text()='×']")
	private WebElement  clickonclose;
	
	public void clickonclose()
	{
		clickonclose.click();
	}
	public void verifyTitle()
	{
		String title= driver.getTitle();
		System.out.println(title);
	}
	
	

}
