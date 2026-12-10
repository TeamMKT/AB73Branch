package automationpractice.AmazonProject_73;

import org.testng.Reporter;
import org.testng.annotations.Test;
import com.microsoft.playwright.Page;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import io.github.cdimascio.dotenv.Dotenv;
import utilities.BaseTest;

public class TC04_SearchAndAddToCart extends BaseTest {
	@Test
	public void search()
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
		//HomePage hp=new HomePage(page,bc);
		hp.search();
	
		Page page1=hp.productClick();
		ProductListPage pl=new ProductListPage(page1);
		pl.productAddCart();
		assertThat(pl.proceedToCheckout).isVisible();
	}

}
