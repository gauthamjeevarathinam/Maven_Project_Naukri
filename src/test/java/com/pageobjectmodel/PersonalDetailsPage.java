package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base;
import com.interfaceelements.PersonalDetailsInterfaceElements;

public class PersonalDetailsPage extends Base implements PersonalDetailsInterfaceElements {
	
	@FindBy(xpath = editPersonal_xpath)
	private WebElement editPersonal;
	
	@FindBy(xpath = gender_xpath)
	private WebElement gender;
	
	@FindBy(xpath = moreInfo_xpath)
	private WebElement moreInfo;
	
	@FindBy(xpath = maritalStatus_xpath)
	private WebElement maritalStatus;
	
	@FindBy(xpath = date_xpath)
	private WebElement date;
	
	
	@FindBy(xpath = selectDate_xpath)
	private WebElement selectDate;
	
	@FindBy(xpath = month_xpath)
	private WebElement month;
	
	@FindBy(xpath = selectMonth_xpath)
	private WebElement selectMonth;
	
	@FindBy(xpath = year_xpath)
	private WebElement year;
	
	@FindBy(xpath = selectYear_xpath)
	private WebElement selectYear;
	
	@FindBy(xpath = category_xpath)
	private WebElement category;
	
	public PersonalDetailsPage() {
		PageFactory.initElements(driver,this);
	}
	
	public void validPersonalDetails() {
		
		explicitWait(editPersonal,"ElementIsClickable",30);
		clickElement(editPersonal);
		
		explicitWait(gender,"ElementIsClickable",30);
		clickElement(gender);
		
		explicitWait(moreInfo,"ElementIsClickable",30);
		clickElement(moreInfo);
		
		explicitWait(maritalStatus,"ElementIsClickable",30);
		clickElement(maritalStatus);
		
		explicitWait(date,"ElementIsClickable",30);
		clickElement(date);
		
		explicitWait(selectDate,"ElementIsClickable",30);
		clickElement(selectDate);
		
		explicitWait(month,"ElementIsClickable",30);
		clickElement(month);
		
		explicitWait(selectMonth,"ElementIsClickable",30);
		clickElement(selectMonth);
		
		explicitWait(year,"ElementIsClickable",30);
		clickElement(year);
		
		explicitWait(selectYear,"ElementIsClickable",30);
		clickElement(selectYear);
	}
	
	
	

}
