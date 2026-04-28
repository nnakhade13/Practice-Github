package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_shodow_rootelement {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[contains(text(),'Shadow')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//section[contains(text(),'Shadow')])[2]")).click();

		//shadow host-->identify the shadow host
		SearchContext shadow_host = driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
		shadow_host.findElement(By.cssSelector("input[type='text']")).sendKeys("nilam");
		//shadow host
		SearchContext shadow_host_pwd = driver.findElement(By.xpath("//form/div[2]")).getShadowRoot();
		shadow_host_pwd.findElement(By.cssSelector("input[type='text']")).sendKeys("akahade");
	}
}