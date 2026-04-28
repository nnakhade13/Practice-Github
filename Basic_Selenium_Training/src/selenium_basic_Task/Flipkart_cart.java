package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//open flipkart and locate CART without using visible Text().
public class Flipkart_cart {
	public static void main(String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		
       //WebElement cart = driver.findElement(By.xpath("//span[@class=\"v1zwn27\" and text()='Cart']"));
       //or
       WebElement cart = driver.findElement(By.xpath("//a[contains(@href,'cart')]"));
        System.out.println(cart.getText());
}
}