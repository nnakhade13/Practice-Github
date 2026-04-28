package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

//open amazon.in, mouseover on Accounts & Lists and write a xpath for signInBtn.
public class Amazon_Sc_2 {
	public static void main(String[]args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Actions action=new Actions(driver);
		
		WebElement account = driver.findElement(By.xpath("//span[contains(text(),'Account & Lists')]"));
		action.moveToElement(account).build().perform();
		driver.findElement(By.xpath("//span[@class=\"nav-action-inner\"]")).click();
		
}
}
