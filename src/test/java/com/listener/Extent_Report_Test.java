package com.listener;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentTest;
import com.base.Base;

public class Extent_Report_Test {
	
	public static ExtentTest extentTest;
	
	@BeforeSuite
	public void extentTestReportStartup() {
		Base base = new Base() {
		};
		base.extentReportStart(null);
	}
	
	@AfterSuite
	 public void extentReportEnd() {
		Base base = new Base() {
	};
		base.extentReportTearDown(null);
	
	}

}
