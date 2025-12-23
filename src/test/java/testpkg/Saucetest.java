package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Saucetest extends Baseclass
{
	@Test
	public void loginpage()
	{
		 test = extent.createTest("Saucetest");
		 Login.sauceLogin("standard_user", "secret_sauce");
		 
		 handleChromepopup();
	}

}
