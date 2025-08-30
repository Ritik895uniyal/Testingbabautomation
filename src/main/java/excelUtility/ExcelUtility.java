/* EXCEL SHEET mai data put kiya or save krra(TESTDATA),  jo project hai usme ek folder banaya(TESTDATA) ka nam se 
 *  or fir rightclick karke (properties) mai jakr path mai jao or jo excelsheet banaye hai use folder mai paste karlo(referesh)
 *  excel se read karne ka liye coding karne hai to ham (excelutility package) mai ek interface bananya hai (Excelutility ) ka nam se
 *  pr code likhenge ham (Baselibrary) mai kyuke Baselibrary har jagah inherit ho rakha hai tumhe alag se object bana kar inherit nhe karna padega .
 *  fir(TextBOXPage) mai usse method bana kar (filldetails) mai fill kar diya, then call kardo (TextBoxTest) se.*/

package excelUtility;

public interface ExcelUtility {
	
	public String getReadData(int sheetno,int row,int col,String path);

}
