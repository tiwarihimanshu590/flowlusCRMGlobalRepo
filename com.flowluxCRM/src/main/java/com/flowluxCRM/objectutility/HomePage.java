package com.flowluxCRM.objectutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	public HomePage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[@data-module=\"system\"]")
	private WebElement homeModule;
	
	@FindBy(xpath = "//div[contains(text(),'Welcome, flowlu video tour, live product demo')]")
	private WebElement welcomeDashLink;
	
	@FindBy(xpath = "//div[contains(text(),'My Dashboard')]")
	private WebElement myDashLink;
	
	@FindBy(xpath = "//a[@data-module=\"task\"]")
	private WebElement taskModule;
	
	@FindBy(xpath = "//a[@class=\"rich-menu-item__top-block-link\"]/descendant::span[contains(text(),\"List View\")]")
	private WebElement listviewLink;
	
	@FindBy(xpath = "//a[@class=\"rich-menu-item__top-block-link\"]/descendant::span[contains(text(), 'Gantt')]")
	private WebElement ganttLink;
	
	@FindBy(xpath = "//a[@data-module=\"crm\"]")
	private WebElement crmModule;
	
	@FindBy(xpath = "//a[@href=\"/_module/crm/view/leads\"]")
	private WebElement pipelineLink;
	
	@FindBy(xpath = "//a[@class=\"rich-menu-item__top-block-link\"]/descendant::span[contains(text(),\"Activities\")]")
	private WebElement activitiesLink;
	
	@FindBy(xpath = "//a[@class=\"rich-menu-item__top-block-link\"]/descendant::span[contains(text(),\"Organizations\")]")
	private WebElement organizationsLink;
	
	@FindBy(xpath = "//a[@class=\"rich-menu-item__top-block-link\"]/descendant::span[contains(text(),\"Contacts\")]")
	private WebElement contactsLink;
	
	@FindBy(xpath = "//a[@class=\"rich-menu-item__top-block-link\"]/descendant::span[contains(text(),\"All Accounts\")]")
	private WebElement allaccountsLink;
	
	@FindBy(xpath = "//a[@data-module=\"calendar\"]")
	private WebElement calendarModule;
	
	@FindBy(xpath = "//a[@data-module=\"st\"]")
	private WebElement projectsModule;
	
	@FindBy(xpath = "//li[@class=\"nav-tab__item\"]/descendant::a[@href=\"/_module/st/view/common?tab=table\"]")
	private WebElement allprojectsLink;
	
	@FindBy(xpath = "//a[@data-module=\"products\"]")
	private WebElement productsModule;
	
	@FindBy(xpath = "//span[@class=\"color-text-default\"and contains(text(),'Products & Services')]")
	private WebElement prodservLink;
	
	@FindBy(xpath = "//a[@data-module=\"fin\"]")
	private WebElement financeModule;
	
	@FindBy(xpath = "//a[@href=\"/_module/fin/view/invoices\"]")
	private WebElement invoiceLink;
	
	@FindBy(xpath = "//a[@href=\"/_module/fin/view/estimates\"]")
	private WebElement estimatesLink;
	
	@FindBy(xpath = "//a[@class=\"dropdown-toggle header-user-control\"]")
	private WebElement userAvatarLink;
	
	@FindBy(id = "js-logout-link")
	private WebElement logoutLink;
	
	@FindBy(xpath = "//a[@data-module=\"system_reports\"]")
	private WebElement reportsModule;
	
	@FindBy(xpath = "//a[@href=\"/_module/crm/report/all_leads?tab=all_leads\"]")
	private WebElement allopportunitiesLink;
	
	
	public WebElement getReportsModule() {
		return reportsModule;
	}

	public WebElement getAllopportunitiesLink() {
		return allopportunitiesLink;
	}

	public WebElement getLogoutLink() {
		return logoutLink;
	}

	public WebElement getUserAvatarLink() {
		return userAvatarLink;
	}

	public WebElement getHomeModule() {
		return homeModule;
	}

	public WebElement getWelcomeDashLink() {
		return welcomeDashLink;
	}

	public WebElement getMyDashLink() {
		return myDashLink;
	}

	public WebElement getTaskModule() {
		return taskModule;
	}

	public WebElement getListviewLink() {
		return listviewLink;
	}

	public WebElement getGanttLink() {
		return ganttLink;
	}

	public WebElement getCrmModule() {
		return crmModule;
	}

	public WebElement getPipelineLink() {
		return pipelineLink;
	}

	public WebElement getActivitiesLink() {
		return activitiesLink;
	}

	public WebElement getOrganizationsLink() {
		return organizationsLink;
	}

	public WebElement getContactsLink() {
		return contactsLink;
	}

	public WebElement getAllaccountsLink() {
		return allaccountsLink;
	}

	public WebElement getCalendarModule() {
		return calendarModule;
	}

	public WebElement getProjectsModule() {
		return projectsModule;
	}

	public WebElement getAllprojectsLink() {
		return allprojectsLink;
	}

	public WebElement getProductsModule() {
		return productsModule;
	}

	public WebElement getProdservLink() {
		return prodservLink;
	}

	public WebElement getFinanceModule() {
		return financeModule;
	}

	public WebElement getInvoiceLink() {
		return invoiceLink;
	}

	public WebElement getEstimatesLink() {
		return estimatesLink;
	}
	
	public void signOut() {
		userAvatarLink.click();
		logoutLink.click();
	}
	
	

	
}



