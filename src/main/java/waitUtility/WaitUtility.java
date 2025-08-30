//interface mai method k body nhe hote hai .
package waitUtility;

import org.openqa.selenium.WebElement;

public interface WaitUtility 
{
	public void waitforclick(WebElement ele );          // agar tum chahte ho ye method  sab k liye kam karre to (global banate hai),or parametrized. or bana rahe hai webelement ka liye
	public void waitforVisibility(WebElement ele,String text );    // kese bhi element mai text enter karna ho to wo visible ho 
	public void waitforalert();

}
