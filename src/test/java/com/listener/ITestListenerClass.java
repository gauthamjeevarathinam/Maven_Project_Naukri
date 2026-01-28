package com.listener;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.base.Base;

public class ITestListenerClass extends Base implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		try {
			Extent_Report_Test.extentTest.pass(result.getMethod().getMethodName() + ":" +"Test Pass",
					MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot()).build());
		} catch (IOException e) {
			e.printStackTrace();
			
		}
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
		Extent_Report_Test.extentTest.pass(result.getMethod().getMethodName() + ":" +"Test Fail",
				MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot()).build());
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
	}

	@Override
	public void onStart(ITestContext context) {
	}

	@Override
	public void onFinish(ITestContext context) {
	}

}
