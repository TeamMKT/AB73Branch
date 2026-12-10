package automationpractice.AmazonProject_73;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import org.testng.annotations.Test;

import io.github.cdimascio.dotenv.Dotenv;
import utilities.BaseTest;

public class TC02_LogintoAmazonandLogout extends BaseTest {
	@Test
	public void loginlogout()
	{
		Dotenv dotenv = Dotenv.load();
		String username = dotenv.get("un");
		String password = dotenv.get("pwd");

		HomePage hp=new HomePage(page,bc);
		page.waitForTimeout(2000);
		hp.hoveroverOnAccountandList();
		hp.signInClick();
		LoginPage lp=new LoginPage(page);
		lp.enterUsername(username);
		lp.continueClick();
		lp.enterPassword(password);
		lp.signInClick();
		assertThat(page).hasTitle("Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
		hp.hoveroverOnAccountandListSignout();
		hp.signOut();
		assertThat(lp.signoutassert).hasText("Sign in or create account");
		
	
	}

}
