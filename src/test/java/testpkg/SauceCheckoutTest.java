package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class SauceCheckoutTest extends Baseclass
{
@Test(dependsOnMethods = "testpkg.SuceCartTest.carttest")
public void checkoutprocess() throws InterruptedException
{
	test = extent.createTest("SauceCheckoutTest");
	Checkout.verifyCheckoutPage();
	test = extent.createTest("SauceCheckoutTest Formfill");
	Checkout.formfill();
	Checkout.clickFinish();
	Checkout.checkoutComplete();
	test = extent.createTest("SauceCheckoutTest Backhome");
	Checkout.backHome();
	test = extent.createTest("SauceCheckoutTest Productpage");
	Checkout.verifyPdctpage();
	test = extent.createTest("SauceCheckoutTest Logout");
	Checkout.logOut();
}

}
