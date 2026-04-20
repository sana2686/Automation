package testngScripts;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.Actitime.genericlibrary.Baseclass;
import com.google.common.io.Files;

public class ListenerImplementation extends Baseclass implements ITestListener {

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("test script is executed completed",true);
		
		}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("execution start",true);
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	
	}

	@Override
	public void onTestFailure(ITestResult result) {
		GetDateAndTime date=new GetDateAndTime();
		String dates = date.getdateAndtime("dd-MM-yyyy hh-mm");
		String name = result.getName();
		TakesScreenshot t=(TakesScreenshot)driver;
		File src=t.getScreenshotAs(OutputType.FILE);
		File dest=new File("./ScreenShot/"+name+" "+dates+".png");
		try {
			Files.copy(src, dest);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
	}

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("test script statred",true);
		}

	@Override
	public void onTestSuccess(ITestResult result) {
		
	}
	
	

}
