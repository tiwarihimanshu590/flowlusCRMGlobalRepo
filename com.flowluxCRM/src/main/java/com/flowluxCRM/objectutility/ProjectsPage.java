package com.flowluxCRM.objectutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectsPage {
	
	WebDriver driver;
	public ProjectsPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[@data-toggle=\"sidepanel\"]")
	private WebElement createBtn;
	
	@FindBy(xpath = "//a[@data-code-with-parent=\"table\"]")
	private WebElement listTab;
	
	@FindBy(xpath = "//a[@data-code-with-parent=\"gantt\"]")
	private WebElement ganttTab;
	
	@FindBy(name = "name")
	private WebElement projnameTB;
	
	@FindBy(name = "save")
	private WebElement saveBtn;
	
	@FindBy(xpath = "//button[@class=\"btn blue   margin-left-20 dropdown-toggle\"]")
	private WebElement createunderprojBtn;
	
	@FindBy(xpath = "//ul[@class=\"dropdown-menu pull-right\"]/descendant::a[@data-toggle=\"sidepanel\" and contains(text(),'New Task')]")
	private WebElement newtaskopt;
	
	@FindBy(name = "name")
	private WebElement tasktitleTB;
	
	@FindBy(name = "save")
	private WebElement savetaskBtn;

	@FindBy(xpath = "//a[@title=\"Wellness Project  Wellness for All\"]")
	private WebElement wellnessprojLink;
	
	
	public WebElement getCreateunderprojBtn() {
		return createunderprojBtn;
	}

	public WebElement getNewtaskopt() {
		return newtaskopt;
	}

	public WebElement getTasktitleTB() {
		return tasktitleTB;
	}

	public WebElement getSavetaskBtn() {
		return savetaskBtn;
	}
	
	public WebElement getWellnessprojLink() {
		return wellnessprojLink;
	}

	public WebElement getCreateBtn() {
		return createBtn;
	}

	public WebElement getListTab() {
		return listTab;
	}

	public WebElement getGanttTab() {
		return ganttTab;
	}

	public WebElement getProjnameTB() {
		return projnameTB;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	

}
