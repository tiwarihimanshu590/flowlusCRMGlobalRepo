package com.flowluxCRM.objectutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OpportunitiesPage {
	
	WebDriver driver;
	public OpportunitiesPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[@data-code=\"all_leads\"]")
	private WebElement allopportunitiesLink;
	
	@FindBy(xpath = "//a[@data-toggle=\"sidepanel\" and text()=\"Office Supplies\"]")
	private WebElement offsuppliesoppLink;
	
	@FindBy(xpath = "//button[@class=\"btn blue   btn blue btn-outline dropdown-toggle\"]")
	private WebElement documentsBtn;
	
	@FindBy(xpath = "//ul[@class=\"dropdown-menu pull-right\" and @role=\"menu\"]/descendant::a[@data-toggle=\"sidepanel\"]/i[contains(text(),'description')]")
	private WebElement invoiceOpt;
	
	@FindBy(name = "save")
	private WebElement saveBtn;
	
	@FindBy(xpath = "//span[@class='hidden-phone']")
	private WebElement invoicenumhead;
	
	
	public WebElement getAllopportunitiesLink() {
		return allopportunitiesLink;
	}

	public WebElement getOffsuppliesoppLink() {
		return offsuppliesoppLink;
	}

	public WebElement getDocumentsBtn() {
		return documentsBtn;
	}

	public WebElement getInvoiceOpt() {
		return invoiceOpt;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getInvoicenumhead() {
		return invoicenumhead;
	}

}
