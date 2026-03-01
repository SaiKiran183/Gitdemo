package introduction;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class Economist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.economist.com/");
		//driver.navigate().forward(); moves to next page
		//driver.navigate().back();moves back previous page
		//driver.navigate().refresh();
		//driver.navigate().to("https://www.economist.com/");does the same thing as the above
		String Element=driver.getTitle();
		int number=Element.length();
		System.out.println(number);
	    String Element1=driver.getCurrentUrl();
	    if(Element1.equals("https://www.economist.com/"))
	       System.out.println("Correct URL");
	    else
	    	   System.out.println("incorrect URL");
	    String Element2=driver.getPageSource();
	    System.out.println(Element2.length());
	    
	    driver.close();
	
	}}

	    

	    
	  
		
		
		
	
