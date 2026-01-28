package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base;
import com.interfaceelements.ProfileSummaryInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class ProfileSummaryPage extends Base implements ProfileSummaryInterfaceElements{
	
	@FindBy (xpath = profileSummary_xpath)
	private WebElement profileSummary;
	
	@FindBy (xpath = addProfileSummary_xpath)
	private WebElement addProfileSummary;
	
	@FindBy (xpath = addInput_xpath)
	private WebElement addInput;
	
	@FindBy (xpath = saveProfileSummary_xpath)
	private WebElement saveProfileSummary;
	
	@FindBy (xpath = cancel_xpath)
	private WebElement cancel;
	
	public ProfileSummaryPage() {
		PageFactory.initElements(driver,this);
	}
	
	public void validProfileSummary() {
		explicitWait(addProfileSummary,"ElementIsClickable",30);
		clickElement(addProfileSummary);
		
		explicitWait(addInput,"ElementIsClickable",30);
		clickElement(addInput);
		passInputByJS(addInput,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("profileSummary"));
//		clickElement(saveProfileSummary);
		
		explicitWait(cancel,"ElementIsClickable",30);
		clickElement(cancel);

	}

}
