package com.flowluxCRM.objectutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CalendarPage {
	
	WebDriver driver;
	public CalendarPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[@data-toggle=\"sidepanel\"]")
	private WebElement createBtn;
	
	@FindBy(xpath = "//button[@class=\"btn blue   dropdown-toggle\"]")
	private WebElement createBtnDD;
	
	@FindBy(xpath = " //ul[@class=\"dropdown-menu pull-right\"]/descendant::a[contains(text(),'New Task')]")
	private WebElement createDDNewTask;
	

}
