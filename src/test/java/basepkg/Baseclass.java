package basepkg;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.Cartpage;
import pagepkg.Checkoutpage;
import pagepkg.Homepage;
import pagepkg.Loginpage;

public class Baseclass 
{
	public static WebDriver driver;
	public static Loginpage Login;
	public static Homepage Home;
	public static Cartpage Cart;
	public static Checkoutpage Checkout;
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
@BeforeTest
    public  void setUp() 
{
	reporter=new ExtentSparkReporter("./Reports/myreport1.html");
	reporter.config().setDocumentTitle("Automation Report");
	reporter.config().setReportName("Functional Test");
	reporter.config().setTheme(Theme.DARK);
	extent=new ExtentReports();
	extent.attachReporter(reporter);
	extent.setSystemInfo("hostname","localhost");
	extent.setSystemInfo("os", "windows 10");
	extent.setSystemInfo("Tester name", "Keerthi");
	extent.setSystemInfo("Browser Name", "Chrome");
	
    	driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }
   @BeforeMethod
   public void bfrmthd()
   {
	  Login = new Loginpage(driver) ;
	  Home  = new Homepage(driver);
	  Cart  = new Cartpage(driver);
	  Checkout = new Checkoutpage(driver,Home);
   }
   
               //   POPUP HANDLING//
   
   public void handleChromepopup()
   {
	   try
	   {
		   Thread.sleep(1200);
		   Robot robot = new Robot();
		   robot.keyPress(KeyEvent.VK_ENTER);
		   robot.keyRelease(KeyEvent.VK_ENTER);
	   }catch(Exception e) {
		   System.out.println("No chrome password found");
	   }
   }
   
   @AfterTest
   public void teardown()
   {
	   extent.flush();
   }
   
@AfterMethod
public void browserclose(ITestResult result)
{
	

        if (result.getStatus() == ITestResult.FAILURE) 
        {
            test.log(Status.FAIL,"test case failed is"+result.getName());
            test.log(Status.FAIL,"test case failed is"+result.getThrowable());
            
        } 
        else if (result.getStatus() == ITestResult.SKIP) 
        {
        	test.log(Status.SKIP,"test case Skipped is"+result.getName());
        }
        else if(result.getStatus()==ITestResult.SUCCESS)
        {
        	
        	test.log(Status.PASS,"test case Passed is"+result.getName());
        	
       
    }
}


}
