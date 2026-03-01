package testRRR.BaseTest;


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;

	public class BaseTest {
	protected WebDriver driver;

	@BeforeMethod
	protected void setUp() {
	 driver = new ChromeDriver();
	 driver.get("http://automationexercise.com");
	}

	@AfterMethod
	protected void tearDown() {
	 if (driver != null) driver.quit();
	}
	}

