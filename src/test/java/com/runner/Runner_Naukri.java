package com.runner;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.base.Base;
import com.listener.Extent_Report_Test;
import com.listener.ITestListenerClass;
import com.pageobjectmanager.PageObjectManager;


@Listeners(ITestListenerClass.class)
public class Runner_Naukri extends Base {
	
	@BeforeSuite
	private void reportStart() {
		extentReportStart(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("reportStart"));
	}
	
	@BeforeClass
	private void propertySetting() {
		launchBrowser(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("browser"));
		getUrl(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("url"));
	}
	
	
	
	@Test(priority = 1)
	private void naukriLogin() {
		Extent_Report_Test.extentTest = extentReports.createTest("NAUKRI APPLICATIOIN TESTING" + ":" +
	Thread.currentThread().getStackTrace()[1].getMethodName().toString()).info("Valid Login Test");
		PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
	}
	
	@Test(priority = 2)
	private void profile() {
		PageObjectManager.getPageObjectManager().getProfileEditingPage().proEdit();
	}
	
	@Test(priority = 3)
	private void resumeHead() throws InterruptedException {
		PageObjectManager.getPageObjectManager().getResumeHeadlinePage().resumeHeadline();
	}
	
	@Test(priority = 4)
	private void keySkills() throws InterruptedException  {
		PageObjectManager.getPageObjectManager().getKeySkillsPage().validKeySkills();
	}
	
	@Test(priority = 5)
	private void employmentDetails() throws InterruptedException {
		PageObjectManager.getPageObjectManager().getEmploymentPage().validEmployment();
	}
	
	@Test(priority = 6)
	private void educationDetails() throws InterruptedException {
		PageObjectManager.getPageObjectManager().getEducationPage().validEducationDetails();
	}
	
	@Test(priority = 7)
	private void iTSkills() throws InterruptedException {
		PageObjectManager.getPageObjectManager().getiTSkillsPage().validItSkills();
	}
	
	@Test(priority = 8)
	private void projectsUpdate() throws InterruptedException {
		PageObjectManager.getPageObjectManager().getProjectsPage().validProjectUpdate();
	}
	
	@Test(priority = 9)
	private void profileSummary() throws InterruptedException {
		PageObjectManager.getPageObjectManager().getProfileSummaryPage().validProfileSummary();
	}
	
	@Test(priority = 10)
	private void careerProfile() throws InterruptedException {
		PageObjectManager.getPageObjectManager().getCareerProfilePage().validCareerProfile();
	}
	
	@Test(priority = 11)
	private void personalDetails() throws InterruptedException {
		PageObjectManager.getPageObjectManager().getPersonalDetailsPage().validPersonalDetails();
	}
	

	
//	@AfterClass
//	private void terminationBrowser() {
//		terminateBrowser();
//	}
//	PageObjectManager.getPageObjectManager().getPersonalDetailsPage().validPersonalDetails();
	
	@AfterSuite
	private void reportEnd() {
		extentReportTearDown(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("reportEnd"));
	}
}
