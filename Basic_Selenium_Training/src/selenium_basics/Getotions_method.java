package selenium_basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Getotions_method {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
        //clicks on book link
		driver.findElement(By.partialLinkText("Books")).click();
		Thread.sleep(2000);
		
		//sort by position dropdown
		WebElement sort=driver.findElement(By.id("products-orderby"));
		
		Select objsel=new Select(sort);
	
			
		//getoption method
		
		List<WebElement> sortby_values = objsel.getOptions();
				
				
		//iteratae on the list to print the values
				
			for(WebElement value:sortby_values) {
					System.out.println(value.getText());	
				}
				
			WebElement display  = driver.findElement(By.id("products-pagesize"));
			
			Select display_drop=new Select(display);
			
			List<WebElement> display_values = display_drop.getOptions();
			
				for(WebElement display_value:display_values ) {
					System.out.println(display_value.getText());
			}
				

}
}