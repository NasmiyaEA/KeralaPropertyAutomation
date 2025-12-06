package testpckg;



import org.testng.annotations.Test;

import basepckg.Baseclssdtdr;
import pagepckg.Pageclss;
import utilitiespckg.UtiliteisClss;


public class Testclss extends Baseclssdtdr{
@Test
public void verifyLoginWithValidCred()
{  
		
		Pageclss ob=new Pageclss(driver);
		String x1="C:\\Users\\nasmi\\Music\\Software Testing\\Works\\datadriven.xlsx";
		String Sheet="Sheet1";
		int rowCount=UtiliteisClss.getRowCount(x1, Sheet);
		for(int i=1;i<rowCount;i++)
		{
			String UserName=UtiliteisClss.getStringCellValue(x1, Sheet, i,0 ); 
			System.out.println("username is"+UserName);
			String passWord=UtiliteisClss.getStringCellValue(x1, Sheet, i,1 );
			System.out.println("password is"+passWord);
			ob.setValues(UserName, passWord);
			ob.loginClick();
		}
}
	
}
