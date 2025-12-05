package com.flowluxCRM.smoketest;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.flowluxCRM.baseutility.BaseClass;
import com.flowluxCRM.objectutility.ContactsPage;
import com.flowluxCRM.objectutility.HomePage;
import com.flowluxCRM.objectutility.ProjectInfoPage;
import com.flowluxCRM.objectutility.ProjectsPage;
import com.flowluxCRM.objectutility.TasksPage;
import com.flowluxCRM.webdriverutility.UtilityClassObject;

public class SmokeClassTest extends BaseClass{

	@Test
	public void createContactTest() throws Exception
	{
		UtilityClassObject.getTest().log(Status.INFO, "Reading data from excel");
		String firstName = el.getDataFromExcel("Smoke", 1, 0)+ jl.getRandomNumber();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to home page");
		HomePage hp = new HomePage(driver);
		wl.waitForElementToBeClickable(driver, hp.getCrmModule(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to create contact page");
		wl.waitForElementToBeClickable(driver, hp.getContactsLink(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Creating new contact");
		ContactsPage cp = new ContactsPage(driver);
		wl.waitForElementToBeClickable(driver, cp.getCreateBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, cp.getFirstnameTB(), 10).sendKeys(firstName);
		cp.getSaveBtn().click();

		By nameTextLocator = By.xpath("//a[text()='"+firstName+"']");
		wl.waitForPresence(driver, nameTextLocator, 10);
		String actualName = driver.findElement(nameTextLocator).getText();
		
		boolean status= actualName.contains(firstName);
		Assert.assertEquals(status, true);
		UtilityClassObject.getTest().log(Status.PASS,"Contact name verified" );
	}

	@Test
	public void createTaskTest() throws Exception 
	{
		UtilityClassObject.getTest().log(Status.INFO, "Reading data from excel");
		String taskTitle = el.getDataFromExcel("Smoke", 1, 1)+ jl.getRandomNumber();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to home page");
		HomePage hp = new HomePage(driver);
		wl.waitForElementToBeClickable(driver, hp.getTaskModule(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to tasks page");
		wl.waitForElementToBeClickable(driver, hp.getListviewLink(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Creating new task");
		TasksPage tp = new TasksPage(driver);
		
		wl.waitForElementToBeClickable(driver, tp.getCreateBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, tp.getTasktitleTB(), 10).sendKeys(taskTitle);
		tp.getSaveBtn().click();

		By taskTextLocator = By.xpath("//a[text()='"+taskTitle+"']");
		wl.waitForPresence(driver, taskTextLocator, 10);
		String actualTask = driver.findElement(taskTextLocator).getText();
		
		boolean status= actualTask.contains(taskTitle);
		Assert.assertEquals(status, true);
		UtilityClassObject.getTest().log(Status.PASS,"Task name verified" );
	}

	
	@Test
	public void createProjectTest() throws Exception 
	{
		UtilityClassObject.getTest().log(Status.INFO, "Reading data from excel");
		String projName = el.getDataFromExcel("Smoke", 1, 2)+ jl.getRandomNumber();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to home page");
		HomePage hp = new HomePage(driver);
		wl.waitForElementToBeClickable(driver, hp.getProjectsModule(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to projects page");
		wl.waitForElementToBeClickable(driver, hp.getAllprojectsLink(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Creating new project");
		ProjectsPage pp = new ProjectsPage(driver);
		
		wl.waitForElementToBeClickable(driver, pp.getCreateBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, pp.getProjnameTB(), 10).sendKeys(projName);
		pp.getSaveBtn().click();

		ProjectInfoPage pip = new ProjectInfoPage(driver);
		String actualName = wl.waitForElementToBeVisible(driver, pip.getProjHeader(), 10).getText();
		boolean status= actualName.contains(projName);
		Assert.assertEquals(status, true);
		UtilityClassObject.getTest().log(Status.PASS,"Project name verified" );
	}

}
