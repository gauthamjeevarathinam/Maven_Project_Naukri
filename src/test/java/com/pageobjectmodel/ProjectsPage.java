package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base;
import com.interfaceelements.ProjectsInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class ProjectsPage extends Base implements ProjectsInterfaceElements{
	
	@FindBy(xpath = projectsMain_xpath)
	private WebElement mainProject;
	
	@FindBy(xpath = addProject_xpath)
	private WebElement addProject;
	
	@FindBy(xpath = projectTitle_xpath)
	private WebElement projectTitle;
	
	@FindBy(xpath = client_xpath)
	private WebElement client;
	
	@FindBy(xpath = projectStatus_xpath)
	private WebElement projectStatus;
	
	@FindBy(xpath = selectWorkedFromYr_xpath)
	private WebElement selectWorkedFromYr;
	
	@FindBy(xpath = selectYearFrom_xpath)
	private WebElement selectYearFrom;
	
	@FindBy(xpath = selectWorkedFromMonth_xpath)
	private WebElement selectYearFromMonth;
	
	@FindBy(xpath = selectMonthFrom_xpath)
	private WebElement selectMonthFrom;
	
//	@FindBy(xpath = selectWorkedTill_xpath)
//	private WebElement selectWorkedTill;
//	
//	@FindBy(xpath = selectYearTill_xpath)
//	private WebElement selectYearTill;
//	
//	@FindBy(xpath = selectMonthTill_xpath)
//	private WebElement selectMonthTill;
	
	@FindBy(xpath = projectDetails_xpath)
	private WebElement projectDetails;
	
	@FindBy(xpath = saveProject_xpath)
	private WebElement saveProject;
	
	@FindBy(xpath = projectsCancel_xpath)
	private WebElement cancel;
	
	
	public ProjectsPage() {
		PageFactory.initElements(driver,this);
	}
	
	public void validProjectUpdate() {
		explicitWait(addProject,"ElementIsClickable",30);
		clickElement(addProject);
		
		explicitWait(projectTitle,"ElementIsClickable",30);
		passInputByJS(projectTitle,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("projectTitle"));
		
		explicitWait(client,"ElementIsClickable",30);
		passInputByJS(client,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("client"));
		
		explicitWait(projectStatus,"ElementIsClickable",30);
		clickElement(projectStatus);
		
		explicitWait(selectWorkedFromYr,"ElementIsClickable",30);
		clickElement(selectWorkedFromYr);
		
		explicitWait(selectYearFrom,"ElementIsVisible",30);
		clickElement(selectYearFrom);
		
		explicitWait(selectYearFromMonth,"ElementIsClickable",30);
		clickElement(selectYearFromMonth);
		
		explicitWait(selectMonthFrom,"ElementIsVisible",30);
		clickElement(selectMonthFrom);
//		
//		clickElement(selectWorkedTill);
//		explicitWait(selectYearTill,"ElementIsVisible",30);
//		clickElement(selectYearTill);
//		//add select month
//		explicitWait(selectMonthTill,"ElementIsVisible",30);
//		clickElement(selectMonthTill);
		
		explicitWait(projectDetails,"ElementIsVisible",30);
		clickElement(projectDetails);
		
		explicitWait(projectDetails,"ElementIsVisible",30);
		passInputByJS(projectDetails,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("projectDetails"));
//		clickElement(saveProject);
		
		explicitWait(cancel,"ElementIsVisible",30);
		clickElement(cancel);
		
	}

}
