/* # =  INTERFACE banaya hai (propertyUtility) package mai  (INTERFACE H ESLIYE BANAYA HAI KYUKE INTERFACE BANAYNGE OR BASELIBRARY MAI IMPLEMENT KAR DENGE KYUKE BASE LIBRARY HAR JAGAH INHERITATE HAI (NA TUMHE INHERIT KARANA HOGA NA OBJECT CREATE KARANA HOGA)
 # = public class baselibrary implements ExcelUtility ,PropertyUtility = (kyuke interface mai  multipleinheritance  ho sakta hai .
 # PATH = path hamne dynamic kar diya kyuke jab jada excel sheet hoynge tab( path) change karna hoga to bahut complex hojayega 
  # c+s+f = structure way mai kardeta hai code .
  #  //DRIVER KA CODE SET KARNA HOGA NHE TO CODE DRIVER TAK NHE PAHUCHEGA 
  # INTERVIEW QUESTION = DATAPROVIDER = dataprovider is a notation  which is responsible to provide  the  multiple set of data for a single step multiple times.
  #       {   EXCEL READ DATA     }
  #  FileInputStream fis = new FileInputStream(path) ; =  FileInputStream EK CLASS HAI OR EXCEL KA( PATH) PASS KARDIYA( FIS) KO .
  #  XSSFWorkbook wb = new XSSFWorkbook (fis);=  XSSFWorkbook EK CLASS HAI ,EXCEL KO OPEN KARNE K LIYE .
  #  XSSFSheet sheet = wb. getSheetAt(sheetno);= EXCEL OPEN HOTE H TUMHE CHAHIYE ( SHEETNO.) 
  #  value = sheet.getRow(row).getCell(col).getStringCellValue();= FIR USKE BAAD ROW OR COLUMN KA ADHAR MAI VALUE DHUNDHENGE OR VALUE MAI STORE KAR LENGE 
  *
  */

package baselibrary;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;

import applicationUtility.ApplicationUtility;
import excelUtility.ExcelUtility;
import propertyUtility.PropertyUtility;
import screenshotUtility.ScreenShotUtility;
import waitUtility.WaitUtility;


public class baselibrary implements ExcelUtility,PropertyUtility,WaitUtility,ApplicationUtility,ScreenShotUtility {
	
	public static WebDriver driver = null;
	
	public void launchUrl(String browserName)
	{   
		
		  if(browserName.equalsIgnoreCase("chrome"))
		  {
			  String driverPath = "C:\\Users\\91895\\eclipse-workspace\\Testingbabautomation\\webdriver\\chromedriver.exe";  
		        System.setProperty("webdriver.chrome.driver", driverPath);
	             driver = new ChromeDriver(); 
		  }
		  else if(browserName.equalsIgnoreCase("firefox"))
		  {
			  String driverPath = "C:\\Users\\91895\\eclipse-workspace\\Testingbabautomation\\webdriver\\geckodriver.exe";  
		        System.setProperty("webdriver.firefox.driver", driverPath);
	             driver = new FirefoxDriver();
		  }
		  else if(browserName.equalsIgnoreCase("edge"))
		  {
			  String driverPath = "C:\\Users\\91895\\eclipse-workspace\\Testingbabautomation\\webdriver\\msedgedriver.exe";  
		        System.setProperty("webdriver.edge.driver", driverPath);
	             driver = new EdgeDriver();
		  }
	        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	        driver.manage().window().maximize();
	        driver.get("https://testingbaba.com/old/");
	}

	@Override
	public String getReadData(int sheetno, int row, int col,String path) {
		String value = " ";
		try {
			FileInputStream fis = new FileInputStream(path) ; 
			 XSSFWorkbook wb = new XSSFWorkbook (fis);
		     XSSFSheet sheet = wb. getSheetAt(sheetno);
			 value = sheet.getRow(row).getCell(col).getStringCellValue();
			
		} catch(Exception e) 
		  
		{
			System.out.println(" Issue in get Read Data :" +e);
			
		}
		return value;
	}
	
	@AfterTest
	public void closebrowser()                                              // current browser close hota hai.
	{
		driver.close();
	}

	@Override
	public String getReadData(String key) {
		String path="C:\\Users\\91895\\eclipse-workspace\\Testingbabautomation\\testData\\config.properties";  //path copy kiya config.properties ka 
		String value = " ";
		try {
			FileInputStream fis = new FileInputStream(path) ;  
			Properties prop = new Properties();   
			prop.load(fis);
			value = prop.getProperty(key);
			} catch(Exception e) 
		  {
			System.out.println(" Issue in get Read Data :" +e);
		  }
		return value;
	}

	@Override
	public void waitforclick(WebElement ele) 
	{
		WebDriverWait wait = new WebDriverWait(driver, 10);            // works on seconds only
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		ele.click();                                                  // jaha jaha click karana hai waha ek line likhne hoge esse acha method mai likh do direct implement kardo time bachega
	}
   @Override
	public void waitforVisibility(WebElement ele,String text) 
	{ 
		WebDriverWait wait = new WebDriverWait(driver, 10);         // works on seconds only
		wait.until(ExpectedConditions.visibilityOf(ele));
		ele.sendKeys(text);                                         //wait wale  method ko kar  diya parameterised kyuke tumhe element bhejna hai kyuke uss element ka liye wo karega wait or sath mai text  bhi bhejo.
	}
   @Override
	public void waitforalert()
	{ 
		WebDriverWait wait = new WebDriverWait(driver, 10);         // works on seconds only
		wait.until(ExpectedConditions.alertIsPresent());
	}

   @Override
   public void doubleclickElement(WebElement ele)                  // ACTIONS class use kar rahe hai kyuke selinium mai (doubleclick,rightclick etc) option nhe hai 
   {
	Actions act = new Actions(driver);                             //hamhne actions perform karana hai or hamhe action perform karna hai browser mai(driver) is liye liya kyuki driver k pass browser ka control hai . 
	act.doubleClick(ele).perform();
	
   }

   @Override
   public void rightclickElement(WebElement ele)
   {
	   Actions act = new Actions(driver);                           //hamhne actions perform karana hai or hamhe action perform karna hai browser mai(driver) is liye liya kyuki driver k pass browser ka control hai . 
		act.contextClick(ele).perform();
   }

   @Override
   public void normalclickElement(WebElement ele)
   {
	   Actions act = new Actions(driver);                            //hamhne actions perform karana hai or hamhe action perform karna hai browser mai(driver) is liye liya kyuki driver k pass browser ka control hai . 
		act.click(ele).perform();
   }

   @Override
   public void getmultipleTabHandle(int index) {
	  Set<String> set = driver.getWindowHandles();                    // return karta hai (set of strings) mtlb 10 window khule hai ye 10 window ko lakar  de dega but string k form mai. or set mai value (HASHING) concept mai  store  hota hai ,
	  ArrayList<String>listofHandle = new ArrayList<String>(set);     //store to kar liya hai ab nikalna bhi to hai.Esma get method kam nhe karega esliye ham convert kar denge (arraylist)mai or uske andar set pass kardo
	  driver.switchTo().window(listofHandle.get(index));              // nikalna hai to get method hai index no. dal denge or switchTo().window use karenge
   }

  
   @Override
   public void uploadfile(String file) {
	   
	   try {
		  
		                                                                                // Copy file path to clipboard
		 StringSelection sel = new StringSelection(file);                             // (Stringselection) class mai (file)share ho gaye = jo bhi file upload karne hai uska esme daal diya.
		 Clipboard  clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();     // bhejna hai clickboard mai to clickboard tumhe nikalna padega .
		 clipboard.setContents(sel, null);                                            // (sel jo bheja hai usse (control c) hua hai) enn (3) line ka code sa (control c) hua hai bss.
		  
		 Robot rob = new Robot();
		 rob.delay(500);                                                              // eska alag wait hai 
		 rob.keyPress(KeyEvent.VK_ENTER);
		 rob.keyRelease(KeyEvent.VK_ENTER);  
		   
		 rob.keyPress(KeyEvent.VK_CONTROL);                                           // VK MTLB VIRTUAL  or ye (control V) ko presskrne ka liye  .
		 rob.keyPress(KeyEvent.VK_V);
		 
		 rob.keyRelease(KeyEvent.VK_CONTROL);                                         // release bhi kar diya 
		 rob.keyRelease(KeyEvent.VK_V);
		 
		 rob.keyPress(KeyEvent.VK_ENTER);                                              // ab karna hai enter press kiya 
		 rob.delay(500);                                                             
		 rob.keyRelease(KeyEvent.VK_ENTER); 
		 } 
	   catch (Exception e) {
		System.out.println("Issue is upload file" +e);
		
	}
	   
 }

   
   @Override
   public void getscreenshot(String filename, String foldername) {                  //filename → screenshot name,foldername → folder where the screenshot will be saved (like pass or failure).
	   String loc = System.getProperty("user.dir");                                 //System.getProperty("user.dir") gives you the project’s root directory (so the path works on any machine without hardcoding).
	   String path = loc + "//screenshot//" + foldername +"//"+ filename+ ".png";   //screenshot// → main folderfoldername → subfolder (pass or failure)filename.png → test method name
	   
	   try {
		
		TakesScreenshot ts = (TakesScreenshot) driver;  
		File src =ts.getScreenshotAs(OutputType.FILE); 
		File des = new File(path); 
		FileUtils.copyFile(src, des);                                             // Copies the screenshot from the temporary file (src) to the final destination (des) using Apache Commons IO
		
		} catch (Exception e) {
		 System.out.println("Issue in get screenshot :" +e);
	} 
	     }
   @AfterMethod
   public void getResultAnalysis(ITestResult result)                            //It receives ITestResult result → contains details about the test that just ran (name, status, etc.).
   {   
	   String name = result.getMethod().getMethodName();                       //Gets the test method name (e.g., loginTest) → used as screenshot filename.
	   if(result.getStatus()==ITestResult.SUCCESS)
	   {
		  getscreenshot(name, "pass"); 
	   }
	   else if(result.getStatus()==ITestResult.FAILURE)
	   {
		   getscreenshot(name, "failure");
	   }
   }
	                                                                          //getscreenshot() handles the actual screenshot saving.

                                                                             //getResultAnalysis() (with @AfterMethod) decides when and where to save it (pass/failure).
   
  


   @Override
   public void selecttext(WebElement ele, String text) 
   {
	 Select sel = new Select(ele);
	 sel.selectByVisibleText(text);
   }

   @Override
   public void selectbyindex(WebElement ele, int index)
   {
	   Select sel = new Select(ele);
		sel.selectByIndex(index); 
	 
   }

   @Override
   public void selectbyvalue(WebElement ele, String value)
   {
	   Select sel = new Select(ele);
		sel.selectByValue(value); 
	
   }

   @Override
   public List<WebElement>getAllOptions(WebElement ele) 
   {
	   Select sel = new Select(ele);
	   List<WebElement>list = sel.getOptions();
	   return list;
   }
   @Override
   public void scrollToElement(WebElement ele)    //interview question build or perform mai kya difference hai
   {                                              // build use hota hai jab ek sath 2 action perform karna ho like(menu)
	   Actions act = new Actions(driver);          // .build().perform(); = se ham single action bhi perform kar lete hai.
		act.moveToElement(ele).build().perform();      // (eg =Menu)  
	
   }
  
  @DataProvider (name= "logincredit")        //A DataProvider is used to supply multiple sets of test data to a test method. dataprovider ka return type hota hai 2d array
   public Object [][]  loginCrentials()
   {
	  return new Object[][]{
			  {"username1","password1"},
			  {"username2","password2"},
			  {"username3","password3"}
       } ;
   }

 
   
	

}
