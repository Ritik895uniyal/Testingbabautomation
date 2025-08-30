/* #LOGIN PAGE = PEHLE URL KO CALL KARNA HAI ESLIYE HAMNE BASELIBRARY KO IMPORT KRA HAI KYUKE (launchUrl();)KA CODE (BASELIBRARY) MAI HAI OR (LOGIN PAGE) KO BHI CALL KARNA HAI TO  HAM OBJECT BANA KR CALL KARENGA . 
 * # RUN KIYA BUT ERROR=(java.lang.illegalstateException:)=  KYUKE YE LINE NHE LIKHA THA =  ( System.setProperty("webdriver.chrome.driver", driverPath);)= //DRIVER KA CODE SET KARNA HOGA NHE TO CODE DRIVER TAK NHE PAHUCHEGA. (FIREFOX HOGA TO CHROME K JAGAH FIREFOX A JAYEGA.)
 * #RUN KIYA  (URL)KHULA BUT (clickonclose) NHE CHLA  ERROR = (JAVA.LANG.NULLPOINTEREXCEPTION)=jis variable mai action perform ho raha ho usme value nhe hai. (PageFactory.initElements(driver,this);)= initialized kiya (driver) means (webdriver) saare variable handle kr le.
 * # public static WebDriver driver = null; = global kar diya kyuke (PageFactory.initElements(driver,this) =( driver) agar method mai hoga to call kaise karenge .
 * # STATIC KEYWORD = KA USE ESLIYE KRRA HAI = STATIC MEANS = PREVIOUS VALUE  KO HATTA DETA HAIN LATEST KO RAKH LETA HAI. 
 * # ERROR = JAVA.LANG.NULLPOINTEREXCEPTION)= URL OPEN HO RAHA HAI PR USKE BAAD NHE CHL RAHA HAI KYUKE =  (baselibrary) mai (driver)  call hua chromedriver mai jaha object bana waha agaye uss class ka kam khatam hua fir destructor call hota hai,
 *  fir tum usse (driver) ko firse call kar raha ho (loginpage) mai pr usme to null agaya hai ,kyuke loginpage mai ata ata usme value null ho gaye hai,but ham chahta hain wo value usko pakad kar rakhe to ham usse ( static) bana lenge.
 * # ob = new LoginPage();     // object ko annotation se attach kara hai  ( @BeforeTest mai dal diya) . or (LoginPage ob ;= global)= 	@Test chalane k liye.
 * # [ verifyTitle()]= direct method hai selenium mai.
 * */
package tests;


import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Parameters;

import baselibrary.baselibrary;
import pages.LoginPage;

public class LoginTest extends baselibrary {
	LoginPage ob ;                               
	
	 @BeforeTest (groups ={"smoke"})
	 // @Parameters("browserName")
	  public void launchurl()
	  {
		  launchUrl("chrome");
		 ob = new LoginPage();     
	}
	@Test(priority=1, groups = {"smoke","sanity","regresion"})
	public void clickonclose()
	{
		
		ob.clickonclose();
	}
	@Test(priority=2,groups = {"smoke","sanity","regresion"})
	public void VerifyTitle()
	{
	 	ob.verifyTitle();
	}
	@Test(dataProvider = "logincredit")
	public void login(String username,String password)
	{
		System.out.println(username + "and " + password);
	}
	
	
	

}
