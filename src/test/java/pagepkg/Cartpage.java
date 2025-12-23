package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Cartpage 
{

	WebDriver driver;
	
	@FindBy(xpath="//span[@class='title']")
	WebElement carttitle;
	
	@FindBy(id="checkout")
	WebElement checkoutbutton;
	
	public Cartpage(WebDriver driver)
	{
        this.driver = driver;
        PageFactory.initElements(driver, this);
}
	public void verifyCartTitle() 
	{
        Assert.assertEquals(carttitle.getText(), "Your Cart");
	}
	public void Checkout()
	{
		checkoutbutton.click();
	}
}

