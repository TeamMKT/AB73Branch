package utilities;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BaseTest {
public	Playwright p1;
public	Browser b1;
public BrowserContext bc;
public	Page page;
	@Parameters("broserengine")
	@BeforeMethod
	public void launch(String nameofbrowser)
	{
		if(nameofbrowser.equals("chromium"))
		{
		 p1=Playwright.create();
	b1=p1.chromium().launch(new LaunchOptions().setHeadless(false));
	bc=b1.newContext();
	page=bc.newPage();
	
		}
		if(nameofbrowser.equals("firefox"))
		{
			p1=Playwright.create();
			b1=p1.firefox().launch(new LaunchOptions().setHeadless(false));
			bc=b1.newContext();
			page=bc.newPage();
		}
		if(nameofbrowser.equals("webkit"))
		{
			p1=Playwright.create();
			b1=p1.webkit().launch(new LaunchOptions().setHeadless(false));
			bc=b1.newContext();
			page=bc.newPage();
		}
		page.navigate("https://www.amazon.in/");
	}
@AfterMethod
public void close()
{
	page.close();
	bc.close();
	b1.close();
	p1.close();
	
}
}
