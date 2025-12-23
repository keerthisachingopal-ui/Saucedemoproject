package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Checkoutpage 
{
	
	WebDriver driver;
	WebDriverWait wait;
	Homepage home;
	
	@FindBy(xpath="//span[@class='title']")
	WebElement checkouttitle;
	
	@FindBy(name="firstName")
	WebElement firstnamefield;
	
	@FindBy(id="last-name")
	WebElement lastnamefield;
	
	@FindBy(name="postalCode")
	WebElement postalcodefield;
	
	@FindBy(id="continue")
	WebElement continuebtn;
	
	@FindBy(id = "finish")
    WebElement finishBtn;
	
	@FindBy(xpath = "//h2[text()='Thank you for your order!']")
    WebElement successMsg;
	
	 @FindBy(id = "back-to-products")
	 WebElement backHomeBtn;

	
	public Checkoutpage(WebDriver driver, Homepage home) 
	{
        this.driver = driver;
        this.home = home;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	}
        public void verifyCheckoutPage()
        {
            Assert.assertEquals(checkouttitle.getText(), "Checkout: Your Information");
        }
        public void formfill() throws InterruptedException 
        {
        	wait.until(ExpectedConditions.visibilityOf(firstnamefield));
        	firstnamefield.sendKeys("Keerthi");
        	Thread.sleep(1000);
        	
        	lastnamefield.sendKeys("Sachin");
        	Thread.sleep(700);
        	
        	postalcodefield.sendKeys("691523");
        	Thread.sleep(700);
        	
        	continuebtn.click();
        	Thread.sleep(700);
        }
        
        public void clickFinish()
        {
        	 wait.until(ExpectedConditions.elementToBeClickable(finishBtn))
             .click();
        }
        public void checkoutComplete() throws InterruptedException
        {
        	Assert.assertTrue(successMsg.isDisplayed(),
                    "Order not completed");
        	Thread.sleep(1000);
        }
        public void backHome()
        {
        	backHomeBtn.click();
        }
        public void verifyPdctpage() throws InterruptedException
        {
        	  Assert.assertEquals(home.pageTitle.getText(), "Products",
                      "Not navigated back to Products page");
        	  Thread.sleep(1000);
        }
        public void logOut() throws InterruptedException
        {
        	Thread.sleep(1000);
        	home.logOut();
        	
        	
        }
}
