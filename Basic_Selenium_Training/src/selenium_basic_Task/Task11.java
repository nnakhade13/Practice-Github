package selenium_basic_Task;


//Select from dropdown Navigate to dropdown page Select options by visible text, value, and index

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Task11 {
	public static void main(String args[]) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://the-internet.herokuapp.com/dropdown");
		Thread.sleep(2000);
		
		driver.findElement(By.id("dropdown")).click();
		
		WebElement dropdown = driver.findElement(By.id("dropdown"));
        Select opt1=new Select(dropdown);
        opt1.selectByVisibleText("Option 1");
        Thread.sleep(2000);
     
        Select opt2=new Select(dropdown); 
        opt2.selectByValue("2");
        Thread.sleep(2000);
		
        
		//another way
		
//		Select dropdown=new Select(driver.findElement(By.id("dropdown")));
//		
//		//by visible text
//		dropdown.selectByVisibleText("Option 1");
//		Thread.sleep(2000);
//		//by value
//		dropdown.selectByValue("2");
//		Thread.sleep(2000);
//		
//		//by index
//		dropdown.selectByIndex(1);
		
}
	
}