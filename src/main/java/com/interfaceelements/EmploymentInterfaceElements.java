package com.interfaceelements;

public interface EmploymentInterfaceElements {
	
	String addEmployment_id = "add-employment";
	String years_id = "exp-years-droopeFor";
	String selectYear_xpath = "//a[text()=' 5 Years ']";
	String months_id = "exp-months-droopeFor";
	String selectMonth_xpath = "//a[text()=' 3 Months '][1]";
	String currentCompany_xpath = "//input[@id='companySugg']";
//	String companyName_xpath = "//div[@id='sugDrp_companySugg']/child::ul/child::li";
//	String selectCompanyName_xpath = "//div[@id='sugDrp_companySugg']/descendant::li/child::div";
	String selectCompanyName_xpath = "//div[contains(text(),'Cognizant')]";
	String currentJob_xpath = "//input[@id='designationSugg']";
//	String jobName_xpath = "//strong[text()='mation Test Engineer']";
	String selectJobName_xpath = "//div[@id='sugDrp_designationSugg']/descendant::li/child::div";
	String startedYear_id = "startedYearFor";
	String year_xpath = "//a[text()=' 2020 ']";
	String startedMonth_id = "startedMonthFor";
	String month_xpath = "//a[text()=' Mar ']";
	String salary_id = "totalAbsCtc_id";
//	String salaryBreak_id = "salaryBreakDownDDFor";
	String skillsUsed_xpath = "//input[@id='keySkillSugg']";
	String jobProfile_xpath = "//textarea[@id='jobDescription']";
	String noticePeriod_id = "noticePeriodFor";
	String selectNoticePeriod_xpath = "//a[text()=' 15 Days or less ']";
	String save_id = "submitEmployment";
	String cancel_xpath = "(//a[@class='cancel-btn'])[3]";
	
}
