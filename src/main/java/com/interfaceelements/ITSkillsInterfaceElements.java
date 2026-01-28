package com.interfaceelements;

public interface ITSkillsInterfaceElements {
	
	String iTSkillMain_xpath = "//span[text()='IT skills'][1]";
	String addDetails_xpath = "//span[text()='Add details']";
	String softwareName_xpath = "//input[@id='itSkillSugg']";
	String selectSoftware_xpath = "//div[text()='Selenium Java']";
	String version_xpath = "//input[@id='version']";
	String lastUsed_id = "lastUsedDroopeFor";
	String lastUsedYear_xpath = "//a[@data-id='lastUsedDroope_2026']";
	String expYear_id = "expYearDroopeFor";
	String selectYear_xpath = "//a[@data-id='expYearDroope_5']";
	String expMonth_id = "expMonthDroopeFor";
	String selectMonth_xpath = "//a[@data-id='expMonthDroope_3']";
	String save_id = "saveITSkills";
	String itSkillsCancel_xpath = "//form[@name='itSkillsForm']//a[@class='cancel-btn']";
	
}
