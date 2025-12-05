package com.flowluxCRM.objectutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TasksPage {

	WebDriver driver;
	public TasksPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[@data-toggle=\"sidepanel\" and contains(text(),'Create')]")
	private WebElement createBtn;
	
	@FindBy(name = "name")
	private WebElement tasktiltleTB;
	
	@FindBy(name = "save")
	private WebElement saveBtn;
	
	@FindBy(partialLinkText = "To-Do List")
	private WebElement todolistTab;
	
	@FindBy(partialLinkText = "Kanban Board")
	private WebElement kanbanTab;
	
	@FindBy(partialLinkText = "List View")
	private WebElement listviewTab;
	
	@FindBy(partialLinkText = "Gantt")
	private WebElement ganttTab;
	
	@FindBy(partialLinkText = "Calendar")
	private WebElement calendarTab;
	
	
	public WebElement getCreateBtn() {
		return createBtn;
	}

	public WebElement getTasktitleTB() {
		return tasktiltleTB;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getTodolistTab() {
		return todolistTab;
	}

	public WebElement getKanbanTab() {
		return kanbanTab;
	}

	public WebElement getListviewTab() {
		return listviewTab;
	}

	public WebElement getGanttTab() {
		return ganttTab;
	}

	public WebElement getCalendarTab() {
		return calendarTab;
	}
	
	
	
}
