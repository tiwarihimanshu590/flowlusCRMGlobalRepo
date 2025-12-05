package com.flowluxCRM.integrationtest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.flowluxCRM.baseutility.BaseClass;
import com.flowluxCRM.objectutility.ContactsPage;
import com.flowluxCRM.objectutility.HomePage;
import com.flowluxCRM.objectutility.InvoicesPage;
import com.flowluxCRM.objectutility.OpportunitiesPage;
import com.flowluxCRM.objectutility.ProjectInfoPage;
import com.flowluxCRM.objectutility.ProjectsPage;
import com.flowluxCRM.webdriverutility.UtilityClassObject;

public class IntegrationClassTest extends BaseClass {

	@Test
	public void createTaskUnderProjectTest() throws Exception
	{
		UtilityClassObject.getTest().log(Status.INFO, "Reading data from excel");
		String taskName = el.getDataFromExcel("Integration", 1, 0)+ jl.getRandomNumber();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to home page");
		HomePage hp = new HomePage(driver);
		wl.waitForElementToBeClickable(driver, hp.getProjectsModule(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to projects page");
		Thread.sleep(2000);
		wl.waitForElementToBeClickable(driver, hp.getAllprojectsLink(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Creating new task under a existing project");
		ProjectsPage pp = new ProjectsPage(driver);
		wl.waitForElementToBeClickable(driver, pp.getWellnessprojLink(), 10).click();

		ProjectInfoPage pip = new ProjectInfoPage(driver);		
		wl.waitForElementToBeClickable(driver, pip.getUnderprojcreateBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, pip.getNewtaskunderprojOpt(), 10).click();
		wl.waitForElementToBeClickable(driver, pip.getTasktitleunderprojTB(), 10).sendKeys(taskName);
		pip.getSaveunderprojBtn().click();
		wl.waitForElementToBeClickable(driver, pip.getTasktabunderprojTab(), 10).click();
		wl.waitForElementToBeClickable(driver, pip.getTasklisttabunderprojTab(), 10).click();


		By taskTextLocator = By.xpath("//a[@data-title=\""+taskName+"\"]");
		wl.waitForPresence(driver, taskTextLocator, 10);
		String actualTask = driver.findElement(taskTextLocator).getText();
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(actualTask, taskName);
		UtilityClassObject.getTest().log(Status.PASS,"Task name verified" );
		soft.assertAll();
	}

	@Test
	public void createOpportunityFromContact() throws Exception
	{
		UtilityClassObject.getTest().log(Status.INFO, "Reading data from excel");
		String opportunityName = el.getDataFromExcel("Integration", 1, 2)+ jl.getRandomNumber();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to home page");
		HomePage hp = new HomePage(driver);
		wl.waitForElementToBeClickable(driver, hp.getCrmModule(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to create contact page");
		wl.waitForElementToBeClickable(driver, hp.getContactsLink(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Creating new task under a  existing project");
		ContactsPage cp = new ContactsPage(driver);
		wl.waitForElementToBeClickable(driver, cp.getHowellcontactLink(), 10).click();
		wl.waitForElementToBeClickable(driver, cp.getCreateunderconBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, cp.getOpportunityOpt(), 10).click();
		wl.waitForElementToBeClickable(driver, cp.getOpportitleTB(), 10).sendKeys(opportunityName);
		cp.getSaveopporBtn().click();
		hp.getReportsModule().click();
		Thread.sleep(2000);
		wl.waitForElementToBeClickable(driver, hp.getAllopportunitiesLink(), 10).click();

		By oppTextLocator = By.xpath("//a[@data-toggle=\"sidepanel\" and text()=\""+opportunityName+"\"]");
		wl.waitForPresence(driver, oppTextLocator, 10);
		String actualOppor = driver.findElement(oppTextLocator).getText();

		SoftAssert soft = new SoftAssert();
		soft.assertEquals(actualOppor, opportunityName);
		UtilityClassObject.getTest().log(Status.PASS,"Organization name verified" );
		soft.assertAll();
	}

	@Test
	public void linkOpportunityToInvoice() throws Exception
	{

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to home page");
		HomePage hp = new HomePage(driver);
		wl.waitForElementToBeClickable(driver, hp.getCrmModule(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to opportunities page");
		wl.waitForElementToBeClickable(driver, hp.getPipelineLink(), 10).click();

		UtilityClassObject.getTest().log(Status.INFO, "Creating new invoice under a  existing opportunity");
		OpportunitiesPage op = new OpportunitiesPage(driver);
		wl.waitForElementToBeClickable(driver, op.getAllopportunitiesLink(), 10).click();
		Thread.sleep(2000);
		wl.waitForElementToBeClickable(driver, op.getOffsuppliesoppLink(), 10).click();
		wl.waitForElementToBeClickable(driver, op.getDocumentsBtn(), 10).click();
		wl.waitForElementToBeClickable(driver, op.getInvoiceOpt(), 10).click();
		wl.waitForElementToBeClickable(driver, op.getSaveBtn(), 10).click();

		By invoiceTextLocator = By.xpath("//span[@class='hidden-phone']");
		wl.waitForPresence(driver, invoiceTextLocator, 10);
		Thread.sleep(2000);
		String fullText = driver.findElement(invoiceTextLocator).getText();
		String invoiceNumber = fullText.replace("Invoice #", "").trim();
		wl.waitForElementToBeClickable(driver, hp.getFinanceModule(), 10).click();
		wl.waitForElementToBeVisible(driver, hp.getInvoiceLink(), 10).click();

		InvoicesPage ip = new InvoicesPage(driver);
		String invoiceIdinFin = wl.waitForElementToBeVisible(driver, ip.getNewinvoiceid(), 10).getText();
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(invoiceIdinFin, invoiceNumber);
		UtilityClassObject.getTest().log(Status.PASS,"Invoice number verified" );
		soft.assertAll();
	}
}
