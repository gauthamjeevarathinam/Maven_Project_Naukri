package com.interfaceelements;

public interface EducationInterfaceElements {
	
	String educationHead_xpath = "//span[text()='Education'][1]";
	String addEducation_xpath = "//span[text()='Add education']";
	String education_id = "highEduFor";
	String selectEducation_xpath ="//a[@data-id='highEdu_1']";
	String institute_xpath = "//input[@id='institute']";
	String selectInstitute_xpath = "//div[@id='sugDrp_institute']/descendant::li/child::div";
	String course_id = "crsFor";
	String selectCourse_xpath = "//a[@data-id='crs_12']";
	String specialization_id = "specializationFor";
	String selectSpecialization_xpath = "//a[@data-id='specialization_846']";
	String courseDuration_id = "yosFieldFor";
	String starting_xpath = "//a[@data-id='yosField_2014']";
	String end_id = "yopFieldFor";
	String ending_xpath = "//a[@data-id='yopField_2018']";
	String gradeField_id = "gradeFieldFor";
	String gradingSystem_xpath = "//a[@data-id='gradeField_3']";
	String grade_xpath = "//input[@id='gradeMarks']";
	String save_id = "saveEducation";
	String educationCancel_xpath = "//form[@name='educationForm']//a[@class='cancel-btn']";

}
