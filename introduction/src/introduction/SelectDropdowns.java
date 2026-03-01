package introduction;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class SelectDropdowns {//applicable only when element has select tag

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement Dropdown=driver.findElement(By.id("country"));
		Select select=new Select(Dropdown);
		select.selectByContainsVisibleText("Canada");
		WebElement Dropdown1=driver.findElement(By.id("colors"));
		Select select1=new Select(Dropdown1);
		select1.selectByIndex(4);
		WebElement Dropdown2=driver.findElement(By.id("animals"));
		Select select2=new Select(Dropdown2);
		//select2.selectByValue("cheetah");
		List<WebElement> options=(select2.getOptions());
		System.out.println(options.size()); 
		for(int i=0;i<options.size();i++)
		System.out.println(options.get(i).getText());
				
		
		
		
		
		
		
		
		
		
	
		
	}

}
