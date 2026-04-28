package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Lenskart {
	public static void main(String[]args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.lenskart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        
		Actions action=new Actions(driver);
		
	WebElement sunglasses = driver.findElement(By.xpath("//a[contains(text(),'SUNGLASSES')]"));
		
		action.moveToElement(sunglasses).build().perform();
		System.out.println(sunglasses.getText());
}
}