package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//how to validate the element color change after clicking the link and how to compare
public class Task10 {
	
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://en.wikipedia.org/wiki/India");
		driver.manage().window().maximize();
		WebElement link = driver.findElement(By.linkText("South Asia"));
		String beforecolor = link.getCssValue("color");
		System.out.println(beforecolor);
		
		link.click();
		
		driver.navigate().back();
		String aftercolor = link.getCssValue("color");
		System.out.println(aftercolor);
		
		System.out.println(beforecolor.equals(aftercolor));
		
		
}
}