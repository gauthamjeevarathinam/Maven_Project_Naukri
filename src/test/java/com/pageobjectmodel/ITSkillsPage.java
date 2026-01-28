package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base;
import com.interfaceelements.ITSkillsInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class ITSkillsPage extends Base implements  ITSkillsInterfaceElements{
	
	@FindBy(xpath = iTSkillMain_xpath)
	private WebElement iTSkillMain;
	
	@FindBy(xpath = addDetails_xpath)
	private WebElement addDetails;
	
	@FindBy(xpath = softwareName_xpath)
	private WebElement softwareName;
	
	@FindBy(xpath = selectSoftware_xpath)
	private WebElement selectSoftware;
	
	@FindBy(xpath = version_xpath)
	private WebElement version;
	
	@FindBy(id = lastUsed_id)
	private WebElement lastUsed;
	
	@FindBy(xpath = lastUsedYear_xpath)
	private WebElement lastUsedYear;
	
	@FindBy(id = expYear_id)
	private WebElement expYear;
	
	@FindBy(xpath = selectYear_xpath)
	private WebElement selectYear;
	
	@FindBy(id = expMonth_id)
	private WebElement expMonth;
	
	@FindBy(xpath = selectMonth_xpath)
	private WebElement selectMonth;
	
	@FindBy(id = save_id)
	private WebElement save;
	
	@FindBy(xpath = itSkillsCancel_xpath)
	private WebElement cancel;
	
	
	public ITSkillsPage() {
		PageFactory.initElements(driver,this);
	}
	
	public void validItSkills() {
		
//		explicitWait(iTSkillMain,"ElementIsClickable",30);
//		clickElement(iTSkillMain);
		
		explicitWait(addDetails,"ElementIsClickable",30);
		clickByJS(addDetails);
		
		explicitWait(softwareName,"ElementIsClickable",30);
		clickElement(softwareName);
		passInputByJS(softwareName,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("skill"));
		
//		explicitWait(selectSoftware,"ElementIsClickable",30);
//		clickElement(selectSoftware);
		
		explicitWait(version,"ElementIsClickable",30);
		clickElement(version);
		passInput(version,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("version"));
		
		explicitWait(lastUsed,"ElementIsClickable",30);
		clickElement(lastUsed);
//		passInputByJS(lastUsed,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("lastUsed"));
		
		explicitWait(lastUsedYear,"ElementIsClickable",30);
		clickElement(lastUsedYear);
		
		explicitWait(expYear,"ElementIsClickable",30);
		clickElement(expYear);
//		passInputByJS(expYear,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("years"));
		
		explicitWait(selectYear,"ElementIsClickable",30);
		clickElement(selectYear);
		
		explicitWait(expMonth,"ElementIsClickable",30);
		clickElement(expMonth);
//		passInputByJS(expMonth,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("months"));
		
		explicitWait(selectMonth,"ElementIsClickable",30);
		clickElement(selectMonth);
		
//		explicitWait(save,"ElementIsClickable",30);
//		clickElement(save);
		
		explicitWait(cancel,"ElementIsClickable",30);
		clickElement(cancel);
		
	}

}
