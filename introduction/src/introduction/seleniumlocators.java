package introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumlocators {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("nav-link-accountList-nav-line-1")).click();
		driver.findElement(By.id("ap_email_login")).sendKeys("saikirangudipati30@gmail.com");
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.xpath("//input[@type='submit']")).click();
        driver.findElement(By.cssSelector("input[class=a-button-input")).click();
        
		
	
		

	}

}
