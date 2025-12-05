package com.flowluxCRM.objectutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.flowluxCRM.webdriverutility.WebDriverUtility;

public class LoginPage extends WebDriverUtility {

	WebDriver driver;
	public LoginPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="email")
	private WebElement usernameTbx;
	
	@FindBy(name="password")
	private WebElement passwordTbx;
	
	@FindBy(xpath = "//button[text()=\"Log In\"]")
	private WebElement loginBtn;
	
	public WebElement getUsernameTbx() {
		return usernameTbx;
	}

	public WebElement getPasswordTbx() {
		return passwordTbx;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	public void loginToApp(String username, String password) 
	{
		usernameTbx.clear();
		usernameTbx.sendKeys(username);
		passwordTbx.sendKeys(password);
		loginBtn.click();
	}
	
	public void loginToApp(String url, String username, String password) 
	{
		
		driver.get(url);
		maximizeWindow(driver);
		usernameTbx.clear();
		usernameTbx.sendKeys(username);
		passwordTbx.sendKeys(password);
		loginBtn.click();
	}
}
