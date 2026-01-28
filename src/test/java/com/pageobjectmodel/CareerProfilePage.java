package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base;
import com.interfaceelements.CareerProfileInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class CareerProfilePage extends Base implements CareerProfileInterfaceElements{
	
	@FindBy (xpath = careerProfile_xpath)
	private WebElement careerProfile;
	
	@FindBy (xpath = editIcon_xpath)
	private WebElement editIcon;
	
	@FindBy (xpath = currentIndustry_xpath)
	private WebElement currentIndustry;
	
	@FindBy (xpath = selectIndustry_xpath)
	private WebElement selectIndustry;
	
	@FindBy (xpath = department_xpath)
	private WebElement department;
	
	@FindBy (xpath = selectDepartment_xpath)
	private WebElement selectdepartment;
	
	@FindBy (xpath = roleCategory_xpath)
	private WebElement roleCategory;
	
	@FindBy (xpath = selectRoleCategory_xpath)
	private WebElement selectrolecategory;
	
	@FindBy (id = jobRole_id)
	private WebElement jobRole;
	
	@FindBy (xpath = selectJobRole_xpath)
	private WebElement selectJobRole;
	
	@FindBy (xpath = desiredJobType_xpath)
	private WebElement desiredJobType;
	
	@FindBy (xpath = desiredEmploymentType_xpath)
	private WebElement desiredEmployment;
	
	@FindBy (xpath = preferedShift_xpath)
	private WebElement preferredShift;
	
	@FindBy (xpath = preferedWorkLocation_xpath)
	private WebElement preferedWorkLocation;
	
	@FindBy (xpath = selectWorkLocation_xpath)
	private WebElement selectWorkLocation;
	
	@FindBy (xpath = expectedSalary_xpath)
	private WebElement expectedSalary;
	
	@FindBy (xpath = cancel_xpath)
	private WebElement cancel;
	
	public CareerProfilePage() {
		PageFactory.initElements(driver,this);
	}
	
	public void validCareerProfile() {
		
		explicitWait(editIcon,"ElementIsClickable",30);
		clickElement(editIcon);
		
		explicitWait(currentIndustry,"ElementIsClickable",30);
		clickElement(currentIndustry);
//		passInputByJS(currentIndustry,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("currentIndustry"));
		
		explicitWait(selectIndustry,"ElementIsClickable",30);
		clickElement(selectIndustry);
		
		explicitWait(department,"ElementIsClickable",30);
		clickElement(department);
//		passInputByJS(department,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("department"));
		
		explicitWait(selectdepartment,"ElementIsClickable",30);
		clickElement(selectdepartment);
		
		explicitWait(roleCategory,"ElementIsClickable",30);
		clickElement(roleCategory);
//		passInputByJS(roleCategory,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("role"));
		
		explicitWait(selectrolecategory,"ElementIsClickable",30);
		clickElement(selectrolecategory);
		
		explicitWait(jobRole,"ElementIsClickable",30);
		clickElement(jobRole);
//		passInputByJS(jobRole,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("jobRole"));
		
		explicitWait(selectJobRole,"ElementIsClickable",30);
		clickElement(selectJobRole);
		
		explicitWait(desiredJobType,"ElementIsClickable",30);
		clickElement(desiredJobType);
		
		explicitWait(desiredEmployment,"ElementIsClickable",30);
		clickElement(desiredEmployment);
		
		explicitWait(preferredShift,"ElementIsClickable",30);
		clickElement(preferredShift);
		
		explicitWait(preferedWorkLocation,"ElementIsClickable",30);
		clickElement(preferedWorkLocation);
		
		explicitWait(selectWorkLocation,"ElementIsClickable",30);
		clickElement(selectWorkLocation);
		
		explicitWait(expectedSalary,"ElementIsClickable",30);
		clickByJS(expectedSalary);
		passInputByJS(expectedSalary,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("expectedSalary"));
		
		explicitWait(cancel,"ElementIsClickable",30);
		clickElement(cancel);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
