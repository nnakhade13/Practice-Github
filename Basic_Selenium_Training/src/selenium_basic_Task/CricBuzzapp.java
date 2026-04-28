package selenium_basic_Task;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CricBuzzapp {
	public static void main(String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.cricbuzz.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		        //create an object of Action class
				Actions action=new Actions(driver);
				
				//move to element
				
				WebElement Rankings=driver.findElement(By.xpath("//a[contains(text(),'Rankings')]"));
				action.moveToElement(Rankings).build().perform();
				
				WebElement  Women=driver.findElement(By.xpath("//a[contains(text(),'ICC Rankings - Women')]"));
				action.moveToElement(Women).click().build().perform();
				
				//here only fetch the name of the player name using static element rank is 7 
                //WebElement rank7 = driver.findElement(By.xpath("//div[text()='7']/../..//div[@class=\"text-base font-medium\" or @class=\"col-span-1 text-base text-right mr-1\"]"));
                //System.out.println(rank7.getText());
				//using findelements we will fetch the both player name and point using stativ element is rank 7
				
				List<WebElement> Rank7 = driver.findElements(By.xpath("//div[text()='7']/../..//div[@class=\"text-base font-medium\" or @class=\"col-span-1 text-base text-right mr-1\"]"));
				for(WebElement name: Rank7) {
					System.out.println(name.getText());
				}
	}

}
