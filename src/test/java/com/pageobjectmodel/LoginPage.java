package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class LoginPage extends Base implements LoginPageInterfaceElements  {
	
	@FindBy(id = login_id)
	private WebElement login;
	
	@FindBy(xpath = username_xpath)
	private WebElement username;
	
	@FindBy(xpath = password_xpath)
	private WebElement password;
	
	@FindBy(xpath = loginButton_xpath)
	private WebElement loginButton;
	
	@FindBy(xpath = profileName_xpath)
	private WebElement profileName;
	
	@FindBy(xpath = popup_xpath)
	private WebElement popup;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	

public void validLogin() {
	clickElement(login);
	explicitWait(username,"visibilityof",30);
	passInput(username,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("email"));
	passInput(password,PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("password"));
	clickElement(loginButton);
	explicitWait(popup,"visibilityof",30);
	clickElement(popup);
	


}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
