package com.flowluxCRM.objectutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InvoicesPage {
	
	WebDriver driver;
	public InvoicesPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "(//div[@class=\"cell-content\"]/a)[1]")
	private WebElement newinvoiceid;
	
	public WebElement getNewinvoiceid() {
		return newinvoiceid;
	}

}
