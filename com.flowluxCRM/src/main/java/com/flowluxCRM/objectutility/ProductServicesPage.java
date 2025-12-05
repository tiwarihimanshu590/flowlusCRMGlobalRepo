package com.flowluxCRM.objectutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductServicesPage {

	WebDriver driver;
	public ProductServicesPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[@data-toggle=\"sidepanel\" and contains(text(),'Create')]")
	private WebElement createBtn;
	
	
}
