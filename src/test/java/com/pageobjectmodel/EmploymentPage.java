package com.pageobjectmodel;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base;
import com.interfaceelements.EmploymentInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class EmploymentPage extends Base implements EmploymentInterfaceElements {

	@FindBy(id = addEmployment_id)
	private WebElement addEmployment;
	
	@FindBy(id = years_id)
	private WebElement years;
	
	@FindBy(xpath = selectYear_xpath)
	private WebElement selectYear;
	
	@FindBy(id = months_id)
	private WebElement months;
	
	@FindBy(xpath = selectMonth_xpath)
	private WebElement selectMonth;
	
	@FindBy(xpath = currentCompany_xpath)
	private WebElement currentCompany;
	
//	@FindBy(xpath = companyName_xpath)
//	private List<WebElement> companyName;
	
	@FindBy(xpath = selectCompanyName_xpath)
	private WebElement selectCompanyName;
	
	@FindBy(xpath = currentJob_xpath)
	private WebElement currentJob;
	
//	@FindBy(xpath = jobName_xpath)
//	private WebElement jobName;
	
	@FindBy(xpath = selectJobName_xpath)
	private WebElement selectJobName;
	
	
	@FindBy(id = startedYear_id)
	private WebElement startedYear;
	
	@FindBy(xpath = year_xpath)
	private WebElement year;
	
	@FindBy(id = startedMonth_id)
	private WebElement startedMonth;
	
	@FindBy(xpath = month_xpath)
	private WebElement month;
	
	@FindBy(id = salary_id)
	private WebElement salary;
	
//	@FindBy(id = salaryBreak_id)
//	private WebElement salaryBreak;
	
	@FindBy(xpath = skillsUsed_xpath)
	private WebElement skillsUsed;
	
	@FindBy(xpath = jobProfile_xpath)
	private WebElement jobProfile;
	
	@FindBy(id = noticePeriod_id)
	private WebElement noticeperiod;
	
	@FindBy(xpath = selectNoticePeriod_xpath)
	private WebElement selectNoticePeriod;
	
	@FindBy(id = save_id)
	private WebElement save;
	
	@FindBy(xpath = cancel_xpath)
	private WebElement cancel;
	
	public EmploymentPage() {
		PageFactory.initElements(driver,this);
	}
	
	public void validEmployment() throws InterruptedException {
		Thread.sleep(3000);
		explicitWait(addEmployment,"visibilityof",30);
		clickElement(addEmployment);
		explicitWait(years,"visibilityof",30);
		clickElement(years);
		explicitWait(selectYear,"visibilityof",30);
		clickElement(selectYear);
		explicitWait(months,"visibilityof",30);
		clickElement(months);
		explicitWait(selectMonth,"visibilityof",30);
		clickElement(selectMonth);
		explicitWait(currentCompany,"visibilityof",30);
		clickElement(currentCompany);
		passInputByJS(currentCompany,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("company"));
//		explicitWait(selectCompanyName,"ElementIsClickable",30);
//		clickElement(selectCompanyName);
//		iterateSelectedOptions(companyName,"cognizant");
		passInputByJS(currentJob,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("job"));
//		explicitWait(selectJobName,"visibilityof",30);
//		clickElement(selectJobName);
//		clickElement(jobName);
		explicitWait(startedYear,"visibilityof",30);
		clickElement(startedYear);
		explicitWait(year,"visibilityof",30);
		clickElement(year);
		explicitWait(startedMonth,"visibilityof",30);
		clickElement(startedMonth);
		explicitWait(month,"visibilityof",30);
		clickElement(month);
		passInputWithEnter(salary,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("salary"));
//		passInputWithEnter(salaryBreak,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("salaryBreak"));
		passInputWithEnter(skillsUsed,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("skillsUsed"));
		passInputWithEnter(jobProfile,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("jobProfile"));
		clickElement(noticeperiod);
		clickElement(selectNoticePeriod);
		clickElement(cancel);
		Thread.sleep(3000);
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
