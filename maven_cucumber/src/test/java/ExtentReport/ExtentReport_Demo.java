package ExtentReport;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReport_Demo {
	static ExtentReports extent;
	static ExtentSparkReporter spark;
	
	@BeforeClass
 public void starttest() {
		extent= new ExtentReports();
		spark= new ExtentSparkReporter("target/Spark.html");
		
	}
	@Test
	public void extenttest() {
		spark.config().setTheme(Theme.DARK);
		spark.config().setDocumentTitle("AutomationReport");
		spark.config().setReportName("ReportDemo");
		extent.attachReporter(spark);
		ExtentTest test =extent.createTest("LoginTest").assignAuthor("Jhansi").assignCategory("smoke").assignDevice("Chrome");
		test.pass("Login Test Successfull");
		test.info("url loaded");
		test.pass("login test completed successfully");
		
		ExtentTest test1=extent.createTest("HomePage test").assignAuthor("Jhansi").assignCategory("regression");
		test1.pass("HomePage Successfull");
		test1.info("value entered");
		test1.fail("Homepage test fails");
		
		WebDriver driver=new ChromeDriver();
		driver.get("http://www.google.co.in");
		if(driver.getTitle().equals("Google1")) {
			test.log(Status.PASS,"Navigated to the specified URL");
		}
		else {
			test.log(Status.FAIL,"Test Failed");
			
		}
		driver.quit();
		
	}
	@AfterMethod
	public void teardowm() {
		extent.flush();
	}
	
	

}
