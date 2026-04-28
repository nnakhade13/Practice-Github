package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_with_closeshadowroot {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
		Thread.sleep(2000);
		
		//login attached text
		driver.findElement(By.xpath("//h1[text()='Login']")).click();
		
		Actions action =new Actions(driver);
		action.sendKeys(Keys.TAB).perform();
		Thread.sleep(2000);
		action.sendKeys("Nilam").perform();
		action.sendKeys(Keys.TAB).perform();
		Thread.sleep(2000);
		action.sendKeys("Akhade").perform();
		
		


}
}