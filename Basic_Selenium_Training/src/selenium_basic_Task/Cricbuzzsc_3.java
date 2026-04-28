package selenium_basic_Task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

//print last batters
public class Cricbuzzsc_3 {
	public static void main(String[]args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.cricbuzz.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        
		Actions action=new Actions(driver);
		
		WebElement ranking = driver.findElement(By.xpath("//a[contains(text(),'Rankings')]"));
		action.moveToElement(ranking).build().perform();
		WebElement womenrank = driver.findElement(By.xpath("//a[contains(text(),'ICC Rankings - Women')]"));
		action.moveToElement(womenrank).click().build().perform();
		
		List<WebElement> last_5_names = driver.findElements(By.xpath("(//div[@class=\"text-base font-medium\"])[position()>last()-5]"));
		
		for(WebElement name:last_5_names) {
			System.out.println(name.getText());
		}
		
		
}
}