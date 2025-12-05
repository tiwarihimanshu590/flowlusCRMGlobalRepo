package com.flowluxCRM.objectutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectInfoPage {

	WebDriver driver;
	public ProjectInfoPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[@class=\"component-editable__content-inner editable2-two-lines \"]")
	private WebElement projHeader;
	
	@FindBy(xpath = "//button[@class=\"btn blue   margin-left-20 dropdown-toggle\"]")
	private WebElement underprojcreateBtn;

	@FindBy(xpath = "(//a[@data-toggle=\"sidepanel\" and contains(text(),'New Task')])[1]")
	private WebElement newtaskunderprojOpt;
	
	@FindBy(name = "name")
	private WebElement tasktitleunderprojTB;
	
	@FindBy(name = "save")
	private WebElement saveunderprojBtn;
	
	@FindBy(xpath = "//a[@data-code=\"project_tasks\"]")
	private WebElement tasktabunderprojTab;
	
	@FindBy(xpath = "//a[@data-code=\"list\"]")
	private WebElement tasklisttabunderprojTab;
	
	public WebElement getUnderprojcreateBtn() {
		return underprojcreateBtn;
	}

	public WebElement getNewtaskunderprojOpt() {
		return newtaskunderprojOpt;
	}

	public WebElement getTasktitleunderprojTB() {
		return tasktitleunderprojTB;
	}

	public WebElement getSaveunderprojBtn() {
		return saveunderprojBtn;
	}

	public WebElement getTasktabunderprojTab() {
		return tasktabunderprojTab;
	}

	public WebElement getTasklisttabunderprojTab() {
		return tasklisttabunderprojTab;
	}

	public WebElement getProjHeader() {
		return projHeader;
	}
	
	
}
