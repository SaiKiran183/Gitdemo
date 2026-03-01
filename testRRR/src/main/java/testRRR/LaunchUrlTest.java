package testRRR;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LaunchUrlTest {

    @Test
    public void launchUrl() {
        // Instantiate ChromeDriver (requires ChromeDriver binary via Selenium Manager or in PATH)
        WebDriver driver = new ChromeDriver();
        
        // Navigate to the target URL
        driver.get("https://www.google.com");
        
        // Print the page title to verify navigation
        System.out.println("Page title is: " + driver.getTitle());
        // Clean up and close the browser
        driver.quit();
    }
}
