package introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebElement Element= driver.findElement(By.id("username"));
		Element.sendKeys("student");
		WebElement Element1= driver.findElement(By.id("password"));
		Element1.sendKeys("Password123");
		WebElement Element2= driver.findElement(By.className("btn"));
		Element2.click();
		driver.close();
	}}

