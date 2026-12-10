package automationpractice.AmazonProject_73;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ProductListPage {

	public Page page1;
	private Locator addToCart;
	private Locator addToWishList;
	 Locator continueAssertion;
	 Locator proceedToCheckout;
		private Locator buynow;
	public void productAddCart()
	{
		addToCart.click();
	}
	public void addToWishList()
	{
		addToWishList.click();
	}
	/*public String proceedToCheckoutAssertion()
	{
		String s2=proceedToCheckout.innerText();	
		return s2;
	}*/
	public void buyNow()
	{
		buynow.click();
	}
	
	
	public ProductListPage(Page page1)
	{
		this.page1=page1;
		addToCart=page1.getByTitle("Add to Shopping Cart");
		addToWishList=page1.getByTitle("Add to Wish List");
		continueAssertion=page1.getByLabel("Continue shopping");
		proceedToCheckout=page1.locator("//input[@name='proceedToRetailCheckout']");
		buynow=page1.getByTitle("Buy Now");
	}

}
