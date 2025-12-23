package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Homepage {
	
	WebDriver driver;

    @FindBy(xpath="//div[@class='app_logo']")
    WebElement swagLabsLogo;

    @FindBy(xpath="//select[@class='product_sort_container']")
    WebElement sortDropdown;

    @FindBy(xpath="//span[@class='title']")
    WebElement pageTitle;

    @FindBy(id="shopping_cart_container")
    WebElement cartIcon;

    @FindBy(xpath="//button[text()='Add to cart']")
    java.util.List<WebElement> addToCartButtons;

    @FindBy(id="react-burger-menu-btn")
    WebElement menuBtn;

    @FindBy(id="logout_sidebar_link")
    WebElement logoutBtn;

    public Homepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void verifyHomePageText() {
        Assert.assertTrue(swagLabsLogo.isDisplayed(), "Swag Labs text not present!");
    }

    public void selectPriceLowToHigh() {
        Select price = new Select(sortDropdown);
        price.selectByVisibleText("Price (low to high)");
    }

    public void verifyTitle() {
        Assert.assertEquals(pageTitle.getText(), "Products");
    }

    public void addAllProductsToCart() {
        for (WebElement pdts : addToCartButtons) {
            pdts.click();
        }
    }

    public void openCart() {
        cartIcon.click();
    }

    public void logOut()
    {
    	menuBtn.click();
    	logoutBtn.click();
    }
}


