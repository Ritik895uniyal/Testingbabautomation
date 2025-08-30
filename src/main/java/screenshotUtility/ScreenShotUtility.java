/* public void getscreenshot(String filename,String foldername);// filename = screenshot ka name jo hoga = filename , kaha rakhna hai wo folder name .method likhenge baselibrary mai .
 *  TakesScreenshot ts = (TakesScreenshot) driver; // (INTERFACE) banaya hai pr uska object nhe bana sakte (esliye typecasting kare hai)object nhe bana sakte todrivermaiconvertkiya.
 *  File src =ts.getScreenshotAs(OutputType.FILE); // .getScreenshotAs= scrrenshot get karne ka liye or uska (type) bhi batana hota hai (OutputType.FILE). or rakhe hai wo (src file ) mai usse lekar aana hai apne project mai ,or project ham bana rahe hai (dynamic) runtime mai create kar rahe hai  or jaise h screenshot aye,khud h folder mai chle jaye  ,method k baad khud call kardete
 *   File des = new File(path); //path k behalf mai folder mai jayega 
	FileUtils.copyFile(src, des);// copy karre file ko FileUtils= ek folder se copy karke dusre folder mai copy kar raha hai 
	public void getResultAnalysis(ITestResult result)  // jo  bhi  method execute hota hai saare detail (pass hua ,fail hua etc) saare detail store kar diya result (ITestResult) jo bhi status aaya pass hua ya fail hua uskoham karenge validate. iTestResult= hai interface 
	   String name = result.getMethod().getMethodName();  // screenshot ka (name) har samay denge to difficult hoga esliye jo (methodname) hoga usse k nam se screenshot name ajaega(jaise clickonelement,clickonpractice)(filename) hoga. 
		   String loc = System.getProperty("user.dir");  // project ka path lekar ajata hai,chahe aap project kese bhi folder mai rakho (dynamically utha leta hai )  
	   String path = loc + "//screenshot//" + foldername +"//"+ filename ".png";// //loc +kahe to rakhna hoga folder mai to (name=screenshot),foldername jo tum doge(pass,fail),filename means image ka name jo hamne dynamically kar diya hai(String name = result.getMethod().getMethodName();)
 * */
package screenshotUtility;

public interface ScreenShotUtility {
	
	public void getscreenshot(String filename,String foldername);                                                      // filename = screenshot ka name jo hoga = filename , kaha rakhna hai wo folder name 

}
