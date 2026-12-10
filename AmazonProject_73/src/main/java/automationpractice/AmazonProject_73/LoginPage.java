package automationpractice.AmazonProject_73;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {

	public Page page;
	
	private Locator username;
	private Locator continuebutton;
	private Locator password;
	private Locator signin;
	 Locator signoutassert;
	
	public void enterUsername(String un)
	{
		username.fill(un);	
	}
	public void continueClick()
	{
		continuebutton.click();	
	}
	public void enterPassword(String pwd)
	{
		password.fill(pwd);	
	}
	public void signInClick()
	{
		signin.click();
	}
	public String signOutAssertion()
	{
		String s1=signoutassert.innerText();
		return s1;
	}
	
	public LoginPage(Page page)
	{
		this.page=page; //
		username=	page.getByLabel("Enter mobile number or email");
		password=	page.locator("#ap_password");
		continuebutton=	page.locator("#continue");
		signin=	page.locator("#signInSubmit");
		signoutassert=page.locator("//div[@id=\"claim-collection-container\"]/h1");

	}
}
