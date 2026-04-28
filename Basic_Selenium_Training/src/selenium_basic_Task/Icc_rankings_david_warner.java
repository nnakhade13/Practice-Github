package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Icc_rankings_david_warner {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.icc-cricket.com/rankings");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		Actions action=new Actions(driver);
		WebElement mens_ranking = driver.findElement(By.xpath("//a[@aria-label=\"mens-batting-rankings\"]"));
		action.moveToElement(mens_ranking).click().build().perform();	
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("(//span[contains(text(),'Full Rankings')])[4]")).click();
		Thread.sleep(2000);
        WebElement score = driver.findElement(By.xpath("//span[text()='Shubman']/ancestor::div[@class=\"si-table-row\"]//span[text()='730']"));
        System.out.println(score.getText());
	}
	}
	
