/* # = selinium mai (doubleclick,rightclick etc)functions nhe hai esliye ham (ACTIONS) CLASS k madad se implement karenge ,base class mai functions banayenge.
 * # = 	public void getmultipleTabHandle(int index); // hamne( parameter) esliye liya hai kyuke multipletab hai  to ham index no. denge jes bhi (TAB) mai jana hai  
 * */

package applicationUtility;

import java.util.List;

import org.openqa.selenium.WebElement;

public interface ApplicationUtility {
	
	public void doubleclickElement(WebElement ele);
	public void rightclickElement(WebElement ele);
	public void normalclickElement(WebElement ele);
	public void getmultipleTabHandle(int index); // hamne( parameter) esliye liya hai kyuke multiple tab hai  to ham index no. denge jes bhi (TAB) mai jana hai.jaise(1st Tab ek index mai,2nd Tab dusre index mai).
	public void uploadfile(String filepath);
	public void selecttext(WebElement ele,String text);   //WebElement ele= webelement ka droupdown haijo locate krke bhejenge sath mai .
	public void selectbyindex(WebElement ele,int index);
	public void selectbyvalue(WebElement ele,String value);
	public List<WebElement>getAllOptions(WebElement ele);
	public void scrollToElement(WebElement ele);

}
