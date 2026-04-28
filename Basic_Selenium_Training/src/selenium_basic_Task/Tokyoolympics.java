package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Tokyoolympics {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.olympics.com/en/olympic-games/tokyo-2020");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Actions action=new Actions(driver);
		WebElement feature = driver.findElement(By.xpath("//h2[text()='Featured Athletes']/ancestor::section[@data-cy=\"featured-athletes\"]"));
		action.scrollToElement(feature).perform();
        Thread.sleep(5000);
        
		WebElement athelete = driver.findElement(By.xpath("//a[@data-cy=\"link\" and text()='Athletes']"));
		action.moveToElement(athelete).click().build().perform();
		Thread.sleep(5000);
		
		WebElement medalist = driver.findElement(By.xpath("//h2[@class=\"sc-4190797-0 erzeuj\"]"));
		action.moveToElement(medalist).build().perform();
		
		
		WebElement gold = driver.findElement(By.xpath("//h3[text()='Emma MCKEON']/ancestor::li[@data-row-id=\"all-athletes-table-row-2\"]//span[text()='4']"));
        System.out.println(gold.getText());
	}
}