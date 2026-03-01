package introduction;

import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
public class Selintro {

	public static void main(String[] args) throws InterruptedException {
		// Browser invoking 
		//System.setProperty("webdriver.chrome.driver","\\Users\\gusaikiran\\Documents\\webdriver\\chromedriver-win64");
ChromeDriver driver=new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.get("https://testautomationpractice.blogspot.com/");
System.out.println(driver.getTitle());
System.out.println(driver.getCurrentUrl());
driver.findElement(By.id("name")).sendKeys("Saikiran");
driver.findElement(By.id("email")).sendKeys("sk@yopmail.com");
driver.findElement(By.id("phone")).sendKeys("9014708558");
driver.findElement(By.id("textarea")).sendKeys("H.no 1-55,Badveedu,Markapuram");
driver.findElement(By.className("form-check-label")).click();
driver.findElement(By.id("monday")).click();
driver.findElement(By.id("country")).click();
//selecting dropdown values
WebElement dropdown = driver.findElement(By.id("country"));
Select select = new Select(dropdown);
select.selectByIndex(9);
WebElement dropdown1 = driver.findElement(By.id("colors"));
Select select1 = new Select(dropdown1);
select1.selectByIndex(5);
WebElement dropdown2 = driver.findElement(By.id("animals"));
Select select2 = new Select(dropdown2);
select2.selectByIndex(5);
driver.findElement(By.id("datepicker")).sendKeys("12/31/2025");
driver.findElement(By.className("hasDatepicker")).sendKeys("30/01/2026");
driver.findElement(By.id("start-date")).click();
driver.findElement(By.id("start-date")).isDisplayed();
WebElement element=driver.findElement(By.id("start-date"));
element.click();
WebElement element1=driver.findElement(By.id("start-date"));
System.out.println(element1.isDisplayed());

//driver.findElement(By.id("start-date")).isSelected();ignoring for now
//driver.findElement(By.id("start-date")).isSelected();ignoring for now
//driver.findElement(By.className("submit-btn")).click();ignoring for now


try {
	driver.wait(10);
} catch (InterruptedException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
driver.close();
}}
