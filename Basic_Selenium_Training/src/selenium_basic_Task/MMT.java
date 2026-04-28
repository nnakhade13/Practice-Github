package selenium_basic_Task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MMT {
	public static void main(String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.makemytrip.com/flights/");
		driver.manage().window().maximize();
		Thread.sleep(10000);
		
		
	   driver.findElement(By.xpath("//span[text()='From']")).click();
	   Thread.sleep(3000);
       driver.findElement(By.xpath("//input[@aria-controls=\"react-autowhatever-1\"]")).sendKeys("Mum");
       Thread.sleep(3000);
       driver.findElement(By.xpath("//span[text()='Mumbai, India']")).click();
       Thread.sleep(3000);
	   driver.findElement(By.xpath("//span[text()='To']")).click();
       Thread.sleep(3000);
       driver.findElement(By.xpath("//input[@aria-controls=\"react-autowhatever-1\"]")).sendKeys("Beng");
       Thread.sleep(3000);
       driver.findElement(By.xpath("//span[text()='Bengaluru, India']")).click();
       Thread.sleep(3000);
       driver.findElement(By.xpath("//span[text()='Departure']")).click();
       Thread.sleep(2000);
       driver.findElement(By.xpath("//div[text()='March 2026']/../..//p[text()='29']")).click();
       Thread.sleep(3000);
       driver.findElement(By.xpath("//a[contains(text(),'Search')]")).click();
       
       
       
	}
	
}