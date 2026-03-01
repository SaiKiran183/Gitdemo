package introduction;

import java.time.Duration;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameSwicthing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://demo.automationtesting.in/Frames.html");
	   driver.switchTo().frame("#Single Iframe");
	   //now try to access the elements on the frame
	   driver.switchTo().defaultContent();// Returns back to the original page
	   

		
		
		
	}

}
