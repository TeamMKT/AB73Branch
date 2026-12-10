package automationpractice.AmazonProject_73;

import org.testng.Reporter;
import org.testng.annotations.Test;

import io.github.cdimascio.dotenv.Dotenv;
import utilities.BaseTest;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
public class TC01_LogintoAmazon extends BaseTest {
@Test
public void login()
{
	Dotenv dotenv = Dotenv.load();
	String username = dotenv.get("un");
	String password = dotenv.get("pwd");
Reporter.log("url is successfully launched");
HomePage hp=new HomePage(page,bc);
page.waitForTimeout(2000);
hp.hoveroverOnAccountandList();
hp.signInClick();
Reporter.log("click on signin is successfull");
LoginPage lp=new LoginPage(page);
lp.enterUsername(username);
lp.continueClick();
lp.enterPassword(password);
lp.signInClick();
Reporter.log("Login is successfull");
assertThat(page).hasTitle("Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
Reporter.log("Testcase is pass");}
}
