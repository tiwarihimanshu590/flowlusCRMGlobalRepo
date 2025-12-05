package com.flowluxCRM.objectutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {
	
	WebDriver driver;
	public ContactsPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[@data-toggle=\"sidepanel\"]")
	private WebElement createBtn;
	
	@FindBy(name = "first_name")
	private WebElement firstnameTB;
	
	@FindBy(name = "save")
	private WebElement saveBtn;
	
	@FindBy(xpath = "//a[@data-toggle=\"sidepanel\" and text()=\"David Howell\"]")
	private WebElement howellcontactLink;
	
	@FindBy(xpath = "//a[@class=\"btn btn-primary dropdown-toggle\"]")
	private WebElement createunderconBtn;
	
	@FindBy(xpath = "//a[@data-toggle=\"sidepanel\" and text()=\"Opportunity\"]")
	private WebElement opportunityOpt;
	
	@FindBy(name = "name")
	private WebElement opportitleTB;
	
	@FindBy(xpath = "//button[@class=\"btn btn-success inline-save btn-primary green\"]")
	private WebElement saveopporBtn;
	
	@FindBy(xpath = "//a[@class=\"btn blue btn blue btn-outline dropdown-toggle\"]")
	private WebElement documentsBtn;
	
	@FindBy(xpath = "//ul[@class=\"dropdown-menu pull-right\"]/descendant::a[@data-toggle=\"sidepanel\" and contains(text(),'Estimate')]")
	private WebElement estimatesOpt;
	
	@FindBy(name = "save")
	private WebElement saveestimateBtn;
	
	@FindBy(xpath = "//input[@class=\"js-fin-items-input-name fin-items-input form__control fin-items-input__with-icon text-overflow\"]")
	private WebElement prodservTB;
	
	@FindBy(xpath = "//div[@id=\"advanced_estimate_terms\"]")
	private WebElement movingtoEle;

	@FindBy(xpath = "//span[@class=\"search-product flw-link-btn\"]")
	private WebElement advsearchoptLink;
	
	@FindBy(xpath = "//a[@data-id=\"2\"]")
	private WebElement prodselectionLink;
	
	@FindBy(xpath = "//button[@data-toggle=\"sidepanel\" and contains(text(),'Convert to Invoice')]")
	private WebElement converttoinvoiceBtn;
	
	@FindBy(xpath = "//button[@class=\"btn btn-success inline-save btn-primary green\"]")
	private WebElement saveinvoiceBtn;
	
	@FindBy(xpath = "//span[@class=\"hidden-phone\"]")
	private WebElement invoiceheader;
	
	@FindBy(xpath = "//button[@data-toggle=\"dropdown\" and contains(text(),'Record payment')]")
	private WebElement recordpayBtn;
	
	@FindBy(xpath = "//a[@data-toggle=\"sidepanel\" and contains(text(),'Without Transaction')]")
	private WebElement withouttranBtn;
	
	@FindBy(name = "save")
	private WebElement savetransBtn;
	
	@FindBy(xpath = "//div[@class=\"ribbon ribbon-shadow ribbon-clip bg-green bg-font-green\" and contains(.,'Paid')]")
	private WebElement paidstatus;
	

	@FindBy(xpath = "//a[@data-code=\"account_documents\"]")
	private WebElement documentsTab;
	
	
	
	
	public WebElement getDocumentsBtn() {
		return documentsBtn;
	}

	public WebElement getEstimatesOpt() {
		return estimatesOpt;
	}

	public WebElement getSaveestimateBtn() {
		return saveestimateBtn;
	}

	public WebElement getProdservTB() {
		return prodservTB;
	}
	
	public WebElement getMovingtoEle() {
		return movingtoEle;
	}

	public WebElement getAdvsearchoptLink() {
		return advsearchoptLink;
	}

	public WebElement getProdselectionLink() {
		return prodselectionLink;
	}

	public WebElement getConverttoinvoiceBtn() {
		return converttoinvoiceBtn;
	}

	public WebElement getSaveinvoiceBtn() {
		return saveinvoiceBtn;
	}

	public WebElement getInvoiceheader() {
		return invoiceheader;
	}

	public WebElement getRecordpayBtn() {
		return recordpayBtn;
	}

	public WebElement getWithouttranBtn() {
		return withouttranBtn;
	}

	public WebElement getSavetransBtn() {
		return savetransBtn;
	}
	
	public WebElement getPaidstatus() {
		return paidstatus;
	}

	public WebElement getDocumentsTab() {
		return documentsTab;
	}

	public WebElement getCreateunderconBtn() {
		return createunderconBtn;
	}

	public WebElement getOpportunityOpt() {
		return opportunityOpt;
	}

	public WebElement getOpportitleTB() {
		return opportitleTB;
	}

	public WebElement getSaveopporBtn() {
		return saveopporBtn;
	}

	public WebElement getHowellcontactLink() {
		return howellcontactLink;
	}

	public WebElement getCreateBtn() {
		return createBtn;
	}

	public WebElement getFirstnameTB() {
		return firstnameTB;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	

}
