package ExtentReport;

import java.sql.ResultSet;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener
{
	public ExtentSparkReporter sparkreporter;  //UI of the Report
	public ExtentReports extent; //Populate common details in Report (Eg. Tester name, browser names, OS, project and module names)
	public ExtentTest test; //Updating the testcase results in Report (Eg. Passed, Failed, Skipped)
	

	public void onStart(ITestContext context)
	
	{
		sparkreporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reportes/myreport.html");
		sparkreporter.config().setReportName("SampleReport");  //Name of the Report
		sparkreporter.config().setDocumentTitle("Functional Test Report"); //Title of the Report
		sparkreporter.config().setTheme(Theme.DARK);
		
		extent= new ExtentReports();
		extent.attachReporter(sparkreporter);
		
		extent.setSystemInfo("QA Tester", "Mohan");
		extent.setSystemInfo("Environment", "Windows");
		extent.setSystemInfo("Browser Name", "Edge");
	}
	
	public void onTestSuccess(ITestResult result)
	{

		test=extent.createTest(result.getName());
		test.log(Status.PASS, "Test case is Passed");
	}
	
	public void onTestFailure(ITestContext result)
	{
	
		test=extent.createTest(result.getName());
		test.log(Status.FAIL, "Test case is Failed");
		
	}
	
	public void onTestSkipped(ITestResult result)
	{
		test=extent.createTest(result.getName());
		test.log(Status.PASS, "Test case is Skipped");
		
	}
	
	public void onFinish(ITestContext context)
	{
		extent.flush();
	}
	
}
