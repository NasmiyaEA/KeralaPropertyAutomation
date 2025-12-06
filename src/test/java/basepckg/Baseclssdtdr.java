package basepckg ;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Baseclssdtdr {
	 public static WebDriver driver;
	 ExtentSparkReporter reporter;
		ExtentTest test;
		ExtentReports extents;
		@BeforeTest
		public void extentReport()
		{
			extents=new ExtentReports();
			reporter=new ExtentSparkReporter("./Reportmaking/keralapropertyReport2.png");
			reporter.config().setDocumentTitle("Automation Report");
			reporter.config().setReportName("Funtional Test");
			reporter.config().setTheme(Theme.DARK);
			extents=new ExtentReports();
			extents.attachReporter(reporter);
			extents.setSystemInfo("Host name", "local host");
			extents.setSystemInfo("os", "Windows10");
			extents.setSystemInfo("tester name", "Nasmiya");
			extents.setSystemInfo("browser name", "chrome");
			driver=new ChromeDriver();
		}
	@BeforeClass
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
	}
	 @BeforeMethod
	    public void createTest() {
	        test = extents.createTest("Kerala Property login");
	    }
	
		
	
	
	@AfterMethod
	public void browserClose(ITestResult result)
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "test case failed is"+result.getName());
			test.log(Status.FAIL, "test case failed is"+result.getThrowable());
			
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "test case skipped is"+result.getName()); 
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "test case passed is "+result.getName());
		}
	}
	 @AfterTest
	    public void endReport() {
	        extents.flush();
	    }

}
