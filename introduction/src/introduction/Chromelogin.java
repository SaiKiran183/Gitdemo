package introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chromelogin {

	public Chromelogin() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.google.com");
		driver.findElement(By.id("input")).sendKeys("Chrome login");
		driver.findElement(By.className("qLRx3b tjvcx GvPZzd cHaqb"));
		driver.findElement(By.className("whsOnd zHQkBf")).sendKeys("gudipatisaikiran715@gmail.com ");
		driver.findElement(By.className("VfPpkd-vQzf8d")).click();
		

	}

}
