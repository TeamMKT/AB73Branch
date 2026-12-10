package automationpractice.AmazonProject_73;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage {

	public Page page;
	public BrowserContext bc;
	
	private Locator accountandlist;
	private Locator signin;
	private Locator signout;
	private Locator accountandlistSignout;
	private Locator searchbox;
	private Locator product;


	public void hoveroverOnAccountandList()
	{
		accountandlist.hover();	
	}
	public void signInClick()
	{
		signin.click();
	}
	public void signOut()
	{
		signout.click();	
	}
	public void hoveroverOnAccountandListSignout()
	{
		accountandlistSignout.hover();	
	}
	public void search()
	{
		searchbox.fill("shoes");
		searchbox.press("Enter");
	}
	public Page productClick()
	{
		Page page1=bc.waitForPage(()->
		{
			product.click();	
		});
	return page1;
	}

	
	
	public HomePage(Page page,BrowserContext bc)
	{
		this.bc = bc;
		this.page=page; //
		
		
		accountandlist=	page.locator("#nav-link-accountList-nav-line-1");
		accountandlistSignout=page.getByLabel("Expand Account and Lists");
		signin=	page.locator("#nav-flyout-ya-signin");
signout=page.locator("//span[text()='Sign Out']");
searchbox=page.getByPlaceholder("Search Amazon.in");
product=page.locator("//div[@class='a-section aok-relative s-image-tall-aspect']").nth(0);


	
}}
