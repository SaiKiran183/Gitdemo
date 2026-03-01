
package introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Locatorspractice extends BaseTest {
	
    public void testLogin() {
        setUp();                 // initializes driver in BaseTest
        System.out.println(driver.getTitle());
       // now accessible	
        tearDown();}
public static void main(String[] args){
	setUp();
	
	String title=driver.getTitle();
	System.out.println(title);
	
	WebElement loginsignup=driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a"));
	loginsignup.click();
	WebElement header=driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/h2"));
	System.out.println(header.isDisplayed());
	driver.findElement(By.name("name")).sendKeys("SK");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]")).sendKeys("SK@yopmail.com");
	driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/button")).submit();
	WebElement Element=driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div[1]/h2/b"));
	Element.isDisplayed();
	driver.findElement(By.id("id_gender1")).click();
	driver.findElement(By.id("name")).sendKeys("Virat Kohli");
	driver.findElement(By.id("email")).isDisplayed();
	driver.findElement(By.id("password")).sendKeys("vk@123");
	WebElement dropdown=driver.findElement(By.id("days"));
	Select select=new Select(dropdown);
	select.selectByIndex(29);
	WebElement dropdown2=driver.findElement(By.id("months"));
	Select select1=new Select(dropdown);
	select1.selectByIndex(5);
	WebElement dropdown3=driver.findElement(By.id("months"));
	Select select2=new Select(dropdown);
	select2.selectByIndex(15);
	driver.findElement(By.id("newsletter")).click();
	driver.findElement(By.id("optin")).click();
	driver.findElement(By.id("first_name")).sendKeys("Saikiran");
	driver.findElement(By.id("last_name")).sendKeys("Gudipati");
	driver.findElement(By.id("company")).sendKeys("IT");
	driver.findElement(By.id("address1")).sendKeys("address1");
	driver.findElement(By.id("address2")).sendKeys("address2");
	WebElement dropdown4=driver.findElement(By.id("country"));
	Select select3=new Select(dropdown);
	select3.selectByValue("India");
	driver.findElement(By.id("state")).sendKeys("Karnataka");
	driver.findElement(By.id("city")).sendKeys("Bangalore");
	driver.findElement(By.id("zipcode")).sendKeys("500367");
	driver.findElement(By.id("mobile_number")).sendKeys("7659787454");
	driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div[1]/form/button"));
	driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/h2/b")).isDisplayed();
	driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();
	System.out.println(driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[10]/a")).isDisplayed());

	
	
	
} 
}
    	

    
    	

