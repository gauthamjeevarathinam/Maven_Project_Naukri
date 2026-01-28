package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base;
import com.interfaceelements.ProfileEditingInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class ProfileEditingPage extends Base implements ProfileEditingInterfaceElements{
	
	@FindBy(xpath = editProfile_xpath)
	private WebElement editProfile;
	
	@FindBy(linkText = profileEdit_linkText)
	private WebElement profileEdit;
	
//	@FindBy(xpath = keySkillsMain_xpath)
//	private WebElement keySkillsMain;
//	
//	
//	@FindBy(xpath = addskills_xpath)
//	private WebElement addSkill;
//	
//	@FindBy(xpath = addInput_xpath)
//	private WebElement addInput;
	
	public ProfileEditingPage() {
		PageFactory.initElements(driver, this);
	}
	
	public  void proEdit() {
		explicitWait(editProfile,"visibilityof",30);
		clickElement(editProfile);
		explicitWait(profileEdit,"visibilityof",30);
		clickElement(profileEdit);
//		explicitWait(keySkillsMain,"visibilityof",30);
//		clickElement(keySkillsMain);
//		explicitWait(addSkill,"visibilityof",30);
//		clickElement(addSkill);
//		passInput(addInput,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("keyskills"));
		//selectMultipleOptions();
		
	}
	
	

}
