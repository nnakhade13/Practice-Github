package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CricbuzzSc_5 {
	public static void main(String[]args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.cricbuzz.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Actions action=new Actions(driver);
		WebElement live_score = driver.findElement(By.xpath("//a[contains(text(),'Live Scores')]"));
		action.moveToElement(live_score).click().build().perform();
		driver.findElement(By.xpath("(//span[text()='Scorecard'])[1]")).click();
		driver.findElement(By.xpath("//a[contains(text(),'Mackenzie Harvey')]/ancestor::div[@class=\"bg-cbLightGrayish dark:bg-cbBkgDark wb:max-w-5xl wb:mx-auto wb:mt-2 wb:mb-40 page-wrapper\"]")).getText();
	}
	//incomplete

}
