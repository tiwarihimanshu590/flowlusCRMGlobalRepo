package com.flowluxCRM.objectutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {
	
	WebDriver driver;
	public OrganizationsPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[@class=\"btn blue  \"]")
	private WebElement createorgBtn;
	
	@FindBy(name = "name")
	private WebElement orgnameTB;
	
	@FindBy(name = "save")
	private WebElement saveorgBtn;
	
	@FindBy(xpath = "//a[@class=\"btn btn-primary dropdown-toggle\"]")
	private WebElement createunderorgBtn;
	
	@FindBy(xpath = "//ul[@class=\"dropdown-menu pull-right\"]/descendant::a[@data-toggle=\"sidepanel\" and text()='Project']")
	private WebElement projectsopt;
	
	@FindBy(xpath = "//input[@name=\"name\"]")
	private WebElement projnameTB;
	
	@FindBy(xpath = "//button[@class=\"btn btn-success inline-save btn-primary green\"]")
	private WebElement projsaveBtn;
	
	
	public WebElement getCreateorgBtn() {
		return createorgBtn;
	}

	public WebElement getOrgnameTB() {
		return orgnameTB;
	}

	public WebElement getSaveorgBtn() {
		return saveorgBtn;
	}

	public WebElement getCreateunderorgBtn() {
		return createunderorgBtn;
	}

	public WebElement getProjectsopt() {
		return projectsopt;
	}

	public WebElement getProjnameTB() {
		return projnameTB;
	}

	public WebElement getProjsaveBtn() {
		return projsaveBtn;
	}
	
	

}
