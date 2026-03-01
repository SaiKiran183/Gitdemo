package introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement Element=driver.findElement(By.id("male"));
		Element.click();
		boolean result=Element.isSelected();
		if (result=true){
		System.out.println(result);}
		else {
			System.out.println("False");}
		WebElement Element1=driver.findElement(By.id("textarea"));
		boolean result1=Element1.isEnabled();
		System.out.println(result1);
		WebElement Element2=driver.findElement(By.className("feed-link"));
		boolean result2=Element2.isDisplayed();
		System.out.println(result2);
		

	}

}
