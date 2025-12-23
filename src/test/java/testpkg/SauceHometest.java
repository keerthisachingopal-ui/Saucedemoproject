package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class SauceHometest extends Baseclass
{
@Test(dependsOnMethods = "testpkg.Saucetest.loginpage")

public void verifyhomepagefunctions()
{
	test = extent.createTest("SauceHometest");
	Home.verifyHomePageText();	
	Home.selectPriceLowToHigh();
	Home.verifyTitle();
	Home.addAllProductsToCart();	
	Home.openCart();
	
}
}
