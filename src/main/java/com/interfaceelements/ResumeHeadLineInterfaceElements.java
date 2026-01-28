package com.interfaceelements;

public interface ResumeHeadLineInterfaceElements {
	
	String addHeadlineMain_xpath = "//span[text()='Resume headline'][1]";
	String addHeadline_xpath = "//span[text()='Add resume headline']";
	String headlineBox_xpath = "//textarea[@id='resumeHeadlineTxt']";
	String save_xpath = "//button[text()='Save']";
	String resumeHeadLineCancel_xpath = "//form[@name='resumeHeadlineForm']//a[@class='cancel-btn']";

}
