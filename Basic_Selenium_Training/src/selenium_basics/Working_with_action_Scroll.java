package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_with_action_Scroll {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
         
		
		Actions action=new Actions(driver);
		//action.scrollByAmount(0, 500).perform();
		
		WebElement my_account = driver.findElement(By.linkText("My account"));
		action.scrollToElement( my_account).perform();

}
}