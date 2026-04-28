package selenium_basic_Task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CricbuzzSc_2 {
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
		//WebElement teams = driver.findElement(By.xpath("(//a[contains(text(),'Teams')])[2]"));
		//without indexing just search anothe attribute and fetch it
       WebElement teams = driver.findElement(By.xpath("//a[contains(text(),'Teams') and @title=\"Teams\"]"));
		action.moveToElement(teams).click().build().perform();
		//scenario 1:-open cricbuzz click on ranking select in ICC Rankings - Women click on teams and print team name,ratings and points
//	List<WebElement> details = driver.findElements(By.xpath("//div[text()='3']/../..//div[@class=\"text-base font-medium\"or @class=\"text-base\"]"));
//		for(WebElement info:details) {
//			System.out.println(info.getText());
//			
//			System.out.println("---------------");
			//scenario 2:-print all the names of the team without entering shri-lanka name using Xpath
		List<WebElement> allteams = driver.findElements(By.xpath("//div[@class=\"text-base font-medium\" and text()!=\"Sri Lanka Women\"]"));
		for(WebElement names:allteams) {
			System.out.println(names.getText());
			
			}
		}
	}

		
	


