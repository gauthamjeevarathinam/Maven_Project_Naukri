package com.interfaceelements;

public interface ProjectsInterfaceElements {

	String projectsMain_xpath = "//span[text()='Projects']";
	String addProject_xpath = "//span[text()='Add project']";
	String projectTitle_xpath = "//input[@id='projectTitle']";
	String client_xpath = "//input[@id='clientName']";
	String projectStatus_xpath = "//label[@for='finished']";
	String selectWorkedFromYr_xpath = "//input[@id='projStartYearFor']";
	String selectYearFrom_xpath = "//a[@data-id='projStartYear_2022']";
	String selectWorkedFromMonth_xpath = "//input[@id='projStartMonthFor']";
	String selectMonthFrom_xpath = "//a[@data-id='projStartMonth_8']";
	String selectWorkedTill_xpath = "//input[@id='projEndYearFor']";
	String selectYearTill_xpath = "//a[@data-id='projEndYear_2025']";
	String selectMonthTill_xpath = "//a[@data-id='projStartMonth_10']";
	String projectDetails_xpath = "//textarea[@id='projectDetails']";
	String saveProject_xpath = "//button[@id='submitProject']";
	String projectsCancel_xpath = "//form[@name='projectDetailsForm']//a[@class='cancel-btn']";

}
