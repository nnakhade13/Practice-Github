package selenium_basic_Task;
//sitch to method their are two methods -active element and newWindow
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task8 {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.amazon.in/?&tag");
		Thread.sleep(2000);
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		
	Set<String> allids = driver.getWindowHandles();
		for (String id : allids) 
		{
			driver.switchTo().window(id);
			String title = driver.getCurrentUrl();
			
				if(title.contains("flipkart"));
				{
					System.out.println(title);
					
					break;
			    }
		}
	}
}
			 
			
	
		
		
	

	
