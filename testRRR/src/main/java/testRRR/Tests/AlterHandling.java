package testRRR.Tests;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AlterHandling {
	@Test
public static void main(String[] args) {
			// TODO Auto-generated method stub
			ChromeDriver driver=new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://testautomationpractice.blogspot.com/");
			//driver.findElement(By.id("alertBtn")).click();
			//driver.switchTo().alert();
			//driver.switchTo().alert().dismiss();
			//driver.findElement(By.id("confirmBtn")).click();
			//System.out.println(driver.switchTo().alert().getText());
			driver.findElement(By.id("promptBtn")).click();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().sendKeys("This is a popup");
			//driver.manage().window().getSize();
			//driver.manage().window().maximize();
			//driver.manage().window().minimize();
			//driver.manage().window().setPosition(null)
			//driver.manage().window().setSize(null);
			
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

