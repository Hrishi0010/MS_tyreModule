package Genric_utility;

import org.testng.*;
import com.aventstack.extentreports.*;
import tyreService_Base_Class.base_tyreServices;

public class Listeners_utility extends base_tyreServices implements ITestListener {

	private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	@Override
	public void onTestStart(ITestResult result) {
		extentTest.set(ExtentManager_utility.getExtent().createTest(result.getMethod().getMethodName()));
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		getTest().log(Status.PASS, "Test Passed");

		//use listenerDriver
		String screenshotPath = Screenshot_utility.captureSuccess(base_tyreServices.listernerDriver,
				result.getMethod().getMethodName());

		getTest().addScreenCaptureFromPath(screenshotPath);
	}

	@Override
	public void onTestFailure(ITestResult result) {

		getTest().log(Status.FAIL, result.getThrowable());

		String screenshotPath = Screenshot_utility.captureFailure(base_tyreServices.listernerDriver,
				result.getMethod().getMethodName());

		getTest().addScreenCaptureFromPath(screenshotPath);
	}

	@Override
	public void onFinish(ITestContext context) {
		ExtentManager_utility.getExtent().flush();
	}

	public static ExtentTest getTest() { 
		return extentTest.get();
	}
}
