package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
///open Flipkart,search mobile, add a mobile into cart, search a Nike shoe,
//add a shoe into cart, go to cart, verify your products are added or not, capture screenshot.
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {
	public static void main(String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("mobile",Keys.ENTER);
		driver.findElement(By.xpath("//div[@class=\"RG5Slk\"]/..//div[text()='realme P4 Lite 5G (Mosaic Blue, 128 GB)']")).click();
		
		
		
		
		
	}

}
