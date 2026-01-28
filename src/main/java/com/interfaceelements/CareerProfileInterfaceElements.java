package com.interfaceelements;

public interface CareerProfileInterfaceElements {
	
	String careerProfile_xpath = "//span[text()='Career profile']";
	String editIcon_xpath = "//span[text()='editOneTheme']";
	String currentIndustry_xpath ="//input[@id='industryFor']";
	String selectIndustry_xpath = "//a[@data-id='industry_109_ITSxPServices']";
	String department_xpath = "//input[@id='fareaDroopeFor']";
	String selectDepartment_xpath = "//a[@data-id='fareaDroope_5']";
	String roleCategory_xpath = "//input[@id='roleCategoryDroopeFor']";
	String selectRoleCategory_xpath = "//a[@data-id='roleCategoryDroope_1027']";
	String jobRole_id = "roleDroopeFor";
	String selectJobRole_xpath ="//div[@id='ul_roleDroope']//a[@data-id='roleDroope_235']";
	String desiredJobType_xpath = "//label[@for='permanent']";
	String desiredEmploymentType_xpath = "//label[@for='fullTime']";
	String preferedShift_xpath = "//label[@for='flexible_shift']";
	String preferedWorkLocation_xpath = "//input[@id='locationSugg']";
	String selectWorkLocation_xpath = "(//div[@class='topCitiesSuggestions']/descendant::li)[4]/child::i[@class='icon']";
	String expectedSalary_xpath = "//input[@class='currency-input ']";
	String cancel_xpath = "//form[@name='desiredProfileForm']//a[@class='cancel-btn']";

}
