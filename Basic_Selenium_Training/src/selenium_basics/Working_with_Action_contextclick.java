package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_with_Action_contextclick {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Thread.sleep(2000);
         
		Actions action=new Actions(driver);
		
		//contextclick method
		WebElement rightclick_btn = driver.findElement(By.xpath("//span[contains(text(),'right')]"));
        action.contextClick(rightclick_btn).build().perform();
        
        action.moveToElement(driver.findElement(By.xpath("//span[text()='Copy']"))).click().build().perform();
}
}