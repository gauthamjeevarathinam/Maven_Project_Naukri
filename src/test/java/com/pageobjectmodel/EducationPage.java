package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base;
import com.interfaceelements.EducationInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class EducationPage extends Base implements EducationInterfaceElements {
	
	@FindBy(xpath = educationHead_xpath)
	private WebElement educationHead;
	
	@FindBy(xpath = addEducation_xpath)
	private WebElement addEducation;

	@FindBy(id = education_id)
	private WebElement education;
	
	@FindBy(xpath = selectEducation_xpath)
	private WebElement selectEducation;
	
	@FindBy(xpath = institute_xpath)
	private WebElement institute;
	
	@FindBy(xpath = selectInstitute_xpath)
	private WebElement selectInstitute;
	
	
	@FindBy(id = course_id)
	private WebElement course;
	
	@FindBy(xpath = selectCourse_xpath)
	private WebElement selectCourse;
	
	@FindBy(id = specialization_id)
	private WebElement specialization;
	
	@FindBy(xpath = selectSpecialization_xpath)
	private WebElement selectSpecialization;
	
	@FindBy(id = courseDuration_id)
	private WebElement courseDuration;
	
	@FindBy(xpath = starting_xpath)
	private WebElement starting;
	
	@FindBy(id = end_id)
	private WebElement end;
	
	
	@FindBy(xpath = ending_xpath)
	private WebElement ending;
	
	@FindBy(id = gradeField_id)
	private WebElement gradeField;
	
	@FindBy(xpath = gradingSystem_xpath)
	private WebElement gradingSystem;
	
	@FindBy(xpath = grade_xpath)
	private WebElement grade;
	
	@FindBy(id = save_id)
	private WebElement save;
	
	@FindBy(xpath = educationCancel_xpath)
	private WebElement cancel;
	
	public EducationPage() {
		PageFactory.initElements(driver,this);
	}
	
	public void validEducationDetails() throws InterruptedException {
		Thread.sleep(3000);
//		clickElement(educationHead);
		explicitWait(addEducation,"ElementIsClickable",30);
		clickElement(addEducation);
		explicitWait(education,"ElementIsClickable",30);
		clickElement(education);
		explicitWait(selectEducation,"ElementIsClickable",30);
		clickElement(selectEducation);
		explicitWait(institute,"ElementIsClickable",30);
		clickElement(institute);
		passInputByJS(institute,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("institute"));
//		explicitWait(selectInstitute,"ElementIsClickable",30);
//		clickByJS(selectInstitute);
		explicitWait(course,"ElementIsClickable",30);
		clickElement(course);
		explicitWait(selectCourse,"ElementIsClickable",30);
		clickElement(selectCourse);
		explicitWait(specialization,"ElementIsClickable",30);
		clickElement(specialization);
		explicitWait(selectSpecialization,"ElementIsClickable",30);
		clickElement(selectSpecialization);
		explicitWait(courseDuration,"ElementIsClickable",30);
		clickElement(courseDuration);
		explicitWait(starting,"ElementIsClickable",30);
		clickElement(starting);
		explicitWait(end,"ElementIsClickable",30);
		clickElement(end);
		explicitWait(ending,"ElementIsClickable",30);
		clickElement(ending);
		explicitWait(gradeField,"ElementIsClickable",30);
		clickElement(gradeField);
		explicitWait(gradingSystem,"ElementIsClickable",30);
		clickElement(gradingSystem);
		explicitWait(grade,"ElementIsClickable",30);
		clickElement(grade);
		passInputByJS(grade,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("mark"));
		explicitWait(cancel,"ElementIsClickable",30);
		clickElement(cancel);
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
