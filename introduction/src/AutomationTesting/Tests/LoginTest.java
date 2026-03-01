package AutomationTesting.Tests;

import org.openqa.selenium.By;

import AutomationTesting.Base.BaseTest;
import AutomationTesting.Utils.TestDataUtils;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;


@Test
public void launchUrl() {
	setUp();
	
	driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")).click();
	WebElement Element=driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/input[2]"));
	Element.sendKeys("sk@yopmail.com");
	WebElement password=driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/input[3]"));
	password.sendKeys("password");
	
	WebElement login=driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/button"));
	login.submit();
}}
	
	
	