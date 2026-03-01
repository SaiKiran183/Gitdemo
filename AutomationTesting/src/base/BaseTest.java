package base;
import org.openqa.selenium.chrome.ChromeDriver;




public class BaseTest {
    protected ChromeDriver driver;

    protected void setUp() {
        driver = new ChromeDriver();
  
    }

    protected void tearDown() {
        if (driver != null) {
            driver.wait(5);
            driver = null;
        }
    }
}
