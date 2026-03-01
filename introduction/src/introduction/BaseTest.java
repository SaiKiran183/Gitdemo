
package introduction;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    protected static ChromeDriver driver;  // accessible in subclasses

    protected static void setUp() {
        driver = new ChromeDriver();
        driver.get("\"https://testautomationpractice.blogspot.com/");
    }

    protected void tearDown() {
        if (driver != null) driver.quit();
    }
}
