package introduction;

import java.time.Duration;
import java.util.Set;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class NavigationMethods {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://www.wikipedia.org/");
		WebElement Element=driver.findElement(By.className("link-box"));
		Element.click();
		WebElement Element1=driver.findElement(By.xpath("//*[@id=\"Welcome_to_Wikipedia\"]/a"));
		Element1.click();
		driver.navigate().back();//navigation commands
		driver.navigate().forward();
		driver.navigate().back();
		String Element2=driver.getWindowHandle();//window handle
		System.out.println(Element2);
		Set<String> Element3=driver.getWindowHandles();//use Set to get window handles
		System.out.println(Element3);
		driver.navigate().refresh();
		driver.quit();
		try {
			driver.wait(10);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
