package selenium_basic_Task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonFetchRealmeMobnames {
	public static void main(String[]args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobile");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		
		driver.findElement(By.xpath("//span[text()='Brands']/../..//span[text()=\"realme\"]")).click();
		
		
		List<WebElement> realme = driver.findElements(By.xpath("//span[contains(text(),'realme ')]"));
		//List<WebElement> realme=driver.findElements(By.xpath("//span[contains(text(),'realme ')]/ancestor::div[@class=\"s-main-slot s-result-list s-search-results sg-row\"]"));
		for(WebElement name:realme) {
			System.out.println(name.getText());
		}
	}

}
//open amazon search mobile ,select realme brand and ony print the names  of realme mobiles  