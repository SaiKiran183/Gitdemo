package introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class IncorrectLogin   {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebElement Element= driver.findElement(By.id("username"));
		Element.sendKeys("incorrectUser");
		WebElement Element1= driver.findElement(By.id("password"));
		Element1.sendKeys("Password123");
		WebElement Element2= driver.findElement(By.className("btn"));
		Element2.click();
		WebElement Element3= driver.findElement(By.id("error"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String title=Element3.getText();
		Element3.isDisplayed();
		System.out.println(title);
		if (title.equals("Your username is invalid!"))
			System.out.println("True");
		else 
			System.out.println("Valid user name");
		
		driver.close();
	}}


