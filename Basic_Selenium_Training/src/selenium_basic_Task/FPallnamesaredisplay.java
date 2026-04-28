package selenium_basic_Task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//scenario:-open flipkart enter iphone and print the all names of iphones...
public class FPallnamesaredisplay {
	public static void main (String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/search?");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("iphone",Keys.ENTER);
		
		//List<WebElement> names = driver.findElements(By.xpath("//div[@class=\"RG5Slk\"]/ancestor::div[@class=\"QSCKDh dLgFEE\"]"));
		List<WebElement> names = driver.findElements(By.xpath("//div[@class=\"QSCKDh dLgFEE\"]//div[@class=\"RG5Slk\"]"));
		for(WebElement name: names) {
			System.out.println(name.getText());
		}
}
}