package selenium_basic_Task;

//drag and drop all circles in the left box

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task2 {
	public static void main(String[] args) throws Exception {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://practice.expandtesting.com/drag-and-drop-circles");
		Thread.sleep(2000);
		
		//drag and drop all circles in the left box
		
		Actions action=new Actions(driver);
		
		WebElement leftbox = driver.findElement(By.id("target"));
		WebElement red = driver.findElement(By.xpath("//div[@class='red']"));
		action.dragAndDrop(red, leftbox).perform();
		Thread.sleep(5000);
		WebElement green = driver.findElement(By.xpath("//div[@class='green']"));
		action.dragAndDrop(green, leftbox).perform();
		Thread.sleep(5000);
		WebElement blue = driver.findElement(By.xpath("//div[@class='blue']"));
		action.dragAndDrop(blue, leftbox).perform();
		Thread.sleep(4000);
		driver.quit();
		
	}

}