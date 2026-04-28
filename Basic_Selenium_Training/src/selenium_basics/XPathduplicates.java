package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathduplicates {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/Dell/OneDrive/Desktop/SELENIUM%20TRAINING/xpath.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/input[1]")).sendKeys("Nilam");
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("Akhade");
		
		

	}

}
