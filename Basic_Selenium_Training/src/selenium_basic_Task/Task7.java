package selenium_basic_Task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//	Interact with multiple checkboxes
//	Select all checkboxes
//	Deselect a specific one
//	Validate if it’s selected or not
//	URL : https://demo.guru99.com/test/radio.html
public class Task7 {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		
		
		List<WebElement> chbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
		for(WebElement chkbox:chbox) {
			
			chkbox.click();
		}
		Thread.sleep(2000);
		WebElement checkbox =driver.findElement(By.xpath("//input[@value='Option 3']"));
		
		System.out.println(checkbox.isSelected());
		checkbox.click();
		System.out.println(checkbox.isSelected());
		//another method is below
		//if checkbox ix not selected then select it
//		for(WebElement chkbox:chbox) {
//			if(!chkbox.isSelected()){
//				chkbox.click();
//				}
		//}
		//deselct 3rd checkbox
		//chbox.get(2).click();
		//validate it is selected or not
         //System.out.println("the third dropdown is selected"); 
         //System.out.println(chbox.get(2).isSelected());
        
		  driver.quit();
	}
	
}
