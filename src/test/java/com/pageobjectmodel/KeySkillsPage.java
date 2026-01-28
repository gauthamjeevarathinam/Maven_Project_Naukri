package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base;
import com.interfaceelements.KeySkillsInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class KeySkillsPage extends Base implements KeySkillsInterfaceElements{
	
	@FindBy(xpath = keySkillsMain_xpath)
	private WebElement keySkillsMain;
	
	@FindBy(xpath = addskills_xpath)
	private WebElement addSkill;
	
	@FindBy(xpath = addInput_xpath)
	private WebElement addInput;
	
	@FindBy(id = keySkillsSave_id)
	private WebElement keySkillsSave;
	
	@FindBy(xpath = keySkillsCancel_xpath)
	private WebElement cancel;
	
	public KeySkillsPage() {
		PageFactory.initElements(driver,this);
	}
	
	public void validKeySkills() throws InterruptedException {
		Thread.sleep(3000);
//		explicitWait(keySkillsMain,"ElementIsClickable",30);
//		clickElement(keySkillsMain);
		explicitWait(addSkill,"ElementIsClickable",30);
		clickElement(addSkill);
		passInput(addInput,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("keyskills"));
//		clickElement(keySkillsSave);
		explicitWait(cancel,"ElementIsClickable",30);
		clickElement(cancel);
		Thread.sleep(3000);
	}
	

}
