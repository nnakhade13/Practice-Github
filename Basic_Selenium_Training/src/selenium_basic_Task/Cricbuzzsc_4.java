package selenium_basic_Task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Cricbuzzsc_4 {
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
		
		//fetch index 8-12 names
		 // List<WebElement> names_8_12 = driver.findElements(By.xpath("(//div[@class=\"text-base font-medium\"])[position()>=8 and position()<=12]"));
		 //		for(WebElement name:names_8_12) {
         //			System.out.println(name.getText());
         //		}
		
		//fetch names and points
		List<WebElement> points_names = driver.findElements(By.xpath("(//div[@class=\"text-base font-medium\"or @class=\"col-span-1 text-base text-right mr-1\"])[position()>=8 and position()<=12]"));
		for(WebElement both:points_names ) {
			System.out.println(both.getText());	
		}

}
}
