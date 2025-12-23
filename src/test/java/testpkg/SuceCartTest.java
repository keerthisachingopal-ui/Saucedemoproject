package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class SuceCartTest extends Baseclass
{
	@Test(dependsOnMethods = "testpkg.SauceHometest.verifyhomepagefunctions")
	public void carttest()
	{
		test = extent.createTest("SauceCartTest");
		Home.openCart();
		test = extent.createTest("SauceCartTest title");
		Cart.verifyCartTitle();
		Cart.Checkout();
	}
	

}
