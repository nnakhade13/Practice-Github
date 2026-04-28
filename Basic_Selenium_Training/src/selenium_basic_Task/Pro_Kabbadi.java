package selenium_basic_Task;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pro_Kabbadi {
	public static void main(String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.prokabaddi.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//click on standings and and fetch all the names of teams that are Qualified...
		driver.findElement(By.xpath("//span[text()='Standings']")).click();
		
	   List<WebElement> names = driver.findElements(By.xpath("//p[@class=\"position\"]/../..//p[@class=\"name\"]"));
		
		for(WebElement name:names) {
			System.out.println(name.getText());
		}
			
	}

}
