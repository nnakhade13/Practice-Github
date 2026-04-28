package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
                      //Handle multiple windows
                     //Click a link that opens new tab/window
                      //Switch to new tab
                        //Perform action
                             //Switch back
                    //URL : https://demoqa.com/browser-windows

public class Task5 {
public static void main(String[] args) throws Exception {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demoqa.com/browser-windows");
	
//click on new tab
	driver.findElement(By.xpath("//button[@id='tabButton']")).click();
	Thread.sleep(2000);
	
	String parent=driver.getWindowHandle();
	for(String window:driver.getWindowHandles()) {
		if(window.equals(parent)) {
			driver.switchTo().window(window);
			driver.close();
		}
	}
	
}
}
