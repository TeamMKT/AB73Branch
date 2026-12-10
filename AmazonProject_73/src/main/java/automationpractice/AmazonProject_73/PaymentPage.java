package automationpractice.AmazonProject_73;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class PaymentPage {
	
	public Page page1;
 Locator payment;

public String PaymentAssertion()
{
	String s3=payment.innerText();
	return s3;
}
public PaymentPage(Page page1)
{
	this.page1=page1;

	payment=page1.locator("//div[@class='a-column a-span8 a-spacing-base']//child::*");
}

}