package selenium_basic_Task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Task1 {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://practice.expandtesting.com/dropdown");
		Thread.sleep(2000);
		
		WebElement selcountry = driver.findElement(By.id("country"));
		Select Obj1=new Select (selcountry);
		//getoption method
		List<WebElement> sortby_values = Obj1.getOptions();
		System.out.println(sortby_values.size());
		
		//iteratae on the list to print the values
		for(WebElement value:sortby_values) {
			System.out.println(value.getText());	
		}
		
	}
}
