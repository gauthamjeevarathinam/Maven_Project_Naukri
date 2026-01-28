package com.interfaceelements;

public interface ProfileSummaryInterfaceElements {
	
	String profileSummary_xpath ="//span[text()='Profile summary']";
	String addProfileSummary_xpath = "//span[text()='Add profile summary']";
	String addInput_xpath ="//textarea[@id='profileSummaryTxt']";
	String saveProfileSummary_xpath ="//button[@type='submit']";
	String cancel_xpath = "//form[@name='profileSummaryForm']//a[@class='cancel-btn']";

}
