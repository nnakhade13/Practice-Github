package selenium_basic_Task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pricea_Name_fetch {
	public static void main (String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/search?");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		
		driver.findElement(By.name("q")).sendKeys("iphone",Keys.ENTER);
		
//WebElement price = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Pink, 128 GB)']/ancestor::div[@class=\"ZFwe0M row\"]//div[@class=\"hZ3P6w DeU9vF\"]"));
        List<WebElement> price = driver.findElements(By.xpath("//div[@class=\"RG5Slk\" or @class=\"hZ3P6w DeU9vF\"]"));
		
		for(WebElement name_price:price) {
			System.out.println(name_price.getText());
		}
}
}
