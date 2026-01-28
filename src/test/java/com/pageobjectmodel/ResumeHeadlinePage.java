package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base;
import com.interfaceelements.ResumeHeadLineInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class ResumeHeadlinePage extends Base implements ResumeHeadLineInterfaceElements  {
	
	@FindBy(xpath = addHeadlineMain_xpath)
	private WebElement addHeadlineMain;
	
	
	@FindBy(xpath = addHeadline_xpath)
	private WebElement addHeadline;
	
	@FindBy(xpath = headlineBox_xpath)
	private WebElement headlineBox;
	
	@FindBy(xpath = save_xpath)
	private WebElement save;
	
	@FindBy(xpath = resumeHeadLineCancel_xpath)
	private WebElement cancel;
	
	
	
	public ResumeHeadlinePage() {
		
		PageFactory.initElements(driver,this);
	}
	
	public void resumeHeadline() throws InterruptedException {
//		explicitWait(addHeadlineMain,"ElementIsClickable",30);
//		clickElement(addHeadlineMain);
		explicitWait(addHeadline,"visibilityof",30);
		clickElement(addHeadline);
		passInput(headlineBox,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("headline"));
		//clickElement(save);
		explicitWait(cancel,"visibilityof",30);
		clickElement(cancel);
		Thread.sleep(3000);
	}

}
