package com.flowluxCRM.endtoendtest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.flowluxCRM.baseutility.BaseClass;
import com.flowluxCRM.objectutility.ContactsPage;
import com.flowluxCRM.objectutility.HomePage;
import com.flowluxCRM.objectutility.OrganizationsPage;
import com.flowluxCRM.objectutility.ProjectsPage;
import com.flowluxCRM.webdriverutility.UtilityClassObject;

public class EndToEndClassTest extends BaseClass {

	@Test
	public void createContactEstimateInvoiceTest() throws Exception
	{
		UtilityClassObject.getTest().log(Status.INFO, "Reading data from excel");
		String contactName = el.getDataFromExcel("EndToEnd", 1, 0)+ jl.getRandomNumber();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to home page");
		HomePage hp = new HomePage(driver);
		wl.waitForElementToBeClickable(driver, hp.getCrmModule(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to create contact page");
		wl.waitForElementToBeClickable(driver, hp.getContactsLink(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Creating new contact");
		ContactsPage cp = new ContactsPage(driver);
		wl.waitForElementToBeClickable(driver, cp.getCreateBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, cp.getFirstnameTB(), 10).sendKeys(contactName);
		cp.getSaveBtn().click();

		By newContactLocator = By.xpath("//a[@data-toggle=\"sidepanel\" and text()=\""+contactName+"\"]");
		wl.waitForPresence(driver, newContactLocator, 10);
		WebElement newContact = driver.findElement(newContactLocator);
		wl.waitForElementToBeClickable(driver, newContact, 10).click();

		
		wl.waitForElementToBeClickable(driver, cp.getDocumentsBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, cp.getEstimatesOpt(), 10).click();
		Thread.sleep(2000);
		wl.movingToElement(driver, cp.getMovingtoEle());
		wl.waitForElementToBeClickable(driver, cp.getProdservTB(), 10).click();
		wl.waitForElementToBeClickable(driver, cp.getAdvsearchoptLink(), 10).click();
		wl.waitForElementToBeClickable(driver, cp.getProdselectionLink(), 10).click();
		cp.getSaveestimateBtn().click();
		wl.waitForElementToBeClickable(driver, cp.getConverttoinvoiceBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, cp.getSaveinvoiceBtn(), 10).click();
		
		String invoiceId = wl.waitForElementToBeVisible(driver, cp.getInvoiceheader(), 10).getText();
		wl.waitForElementToBeClickable(driver, cp.getRecordpayBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, cp.getWithouttranBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, cp.getSavetransBtn(), 10).click();
		String expectedpayStatus = wl.waitForElementToBeVisible(driver, cp.getPaidstatus(), 10).getText();
		
		wl.waitForElementToBeClickable(driver, hp.getFinanceModule(), 10).click();
		wl.waitForElementToBeVisible(driver, hp.getInvoiceLink(), 10).click();
		
		String invoiceNumber = invoiceId.replace("Invoice #", "").trim();
		
		By invoiceTextLocator = By.xpath("//a[@data-toggle=\"sidepanel\" and contains(text(),'"+invoiceNumber+"')]/ancestor::td/following-sibling::td[4]/descendant::span[@class=\"font-green\"]");
		wl.waitForPresence(driver, invoiceTextLocator, 10);
		String actualpayStatus = driver.findElement(invoiceTextLocator).getText();
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(actualpayStatus, (expectedpayStatus));
		UtilityClassObject.getTest().log(Status.PASS,"Payment status verified" );
		soft.assertAll();

	}

	@Test
	public void createOrgProjectTest() throws Exception
	{
		UtilityClassObject.getTest().log(Status.INFO, "Reading data from excel");
		String organizationName = el.getDataFromExcel("EndToEnd", 1, 1)+ jl.getRandomNumber();
		String projectName = el.getDataFromExcel("EndToEnd", 1, 2)+ jl.getRandomNumber();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to home page");
		HomePage hp = new HomePage(driver);
		wl.waitForElementToBeClickable(driver, hp.getCrmModule(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to  organizations page");
		wl.waitForElementToBeClickable(driver, hp.getOrganizationsLink(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Creating new organization");
		OrganizationsPage op = new OrganizationsPage(driver);
		wl.waitForElementToBeClickable(driver, op.getCreateorgBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, op.getOrgnameTB(), 10).sendKeys(organizationName);
		op.getSaveorgBtn().click();
		
		By newOrgLocator = By.xpath("//a[@data-toggle=\"sidepanel\" and text()=\""+organizationName+"\"]");
		wl.waitForPresence(driver, newOrgLocator, 10);
		WebElement newOrg = driver.findElement(newOrgLocator);
		wl.waitForElementToBeClickable(driver, newOrg, 10).click();
				
		wl.waitForElementToBeClickable(driver, op.getCreateunderorgBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, op.getProjectsopt(), 10).click();
		wl.waitForElementToBeClickable(driver, op.getProjnameTB(), 10).sendKeys(projectName);
		op.getProjsaveBtn().click();
				
		wl.waitForElementToBeClickable(driver, hp.getProjectsModule(), 10).click();
		Thread.sleep(2000);
		wl.waitForElementToBeClickable(driver, hp.getAllprojectsLink(), 10).click();
		
		By projTextLocator = By.xpath("//a[@title=\""+projectName+"  "+organizationName+"\"]/div");
		wl.waitForPresence(driver, projTextLocator, 10);
		String actualProjName = driver.findElement(projTextLocator).getText();
		
		By orgTextLocator = By.xpath("//a[@title=\""+projectName+"  "+organizationName+"\"]/small");
		wl.waitForPresence(driver, orgTextLocator, 10);
		String actualOrgName = driver.findElement(orgTextLocator).getText();
				
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(actualProjName, projectName);
		UtilityClassObject.getTest().log(Status.PASS,"Project name verified" );
		soft.assertEquals(actualOrgName, organizationName);
		UtilityClassObject.getTest().log(Status.PASS,"Organization name verified" );
		soft.assertAll();
		
	}
	
	@Test
	public void createProjectTaskTest() throws Exception
	{
		UtilityClassObject.getTest().log(Status.INFO, "Reading data from excel");
		String projectName = el.getDataFromExcel("EndToEnd", 1, 2)+ jl.getRandomNumber();
		String taskName = el.getDataFromExcel("EndToEnd", 1, 3)+ jl.getRandomNumber();
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigating to home page");
		HomePage hp = new HomePage(driver);
		wl.waitForElementToBeClickable(driver, hp.getProjectsModule(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to  projects page");
		wl.waitForElementToBeClickable(driver, hp.getAllprojectsLink(), 10).click();
		
		ProjectsPage pp = new ProjectsPage(driver);
		
		wl.waitForElementToBeClickable(driver, pp.getCreateBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, pp.getProjnameTB(), 10).sendKeys(projectName);
		pp.getSaveBtn().click();
		wl.waitForElementToBeClickable(driver, pp.getCreateunderprojBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, pp.getNewtaskopt(), 10).click();
		wl.waitForElementToBeClickable(driver, pp.getTasktitleTB(), 10).sendKeys(taskName);
		pp.getSavetaskBtn().click();
		
		wl.waitForElementToBeClickable(driver, hp.getTaskModule(), 10).click();
		wl.waitForElementToBeVisible(driver, hp.getListviewLink(), 10).click();

		By taskTextLocator = By.xpath("//a[@data-title=\""+taskName+"\"]");
		wl.waitForPresence(driver, taskTextLocator, 10);
		String actualTaskName = driver.findElement(taskTextLocator).getText();
		
		By projectTextLocator = By.xpath("//a[@data-title=\""+taskName+"\"]/ancestor::td/following-sibling::td[10]/descendant::a");
		wl.waitForPresence(driver, projectTextLocator, 10);
		String actualProjectName = driver.findElement(projectTextLocator).getText();
		
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(actualTaskName, taskName);
		UtilityClassObject.getTest().log(Status.PASS,"Task name verified" );
		soft.assertEquals(actualProjectName, projectName);
		UtilityClassObject.getTest().log(Status.PASS,"Project name verified" );
		soft.assertAll();
		
	}

}
