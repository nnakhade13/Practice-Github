package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tooltipvalidation {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		String exptooltip = "Search for Products, Brands and More";
		
		WebElement searchbtn = driver.findElement(By.name("q"));
		String searchtooltip = searchbtn.getDomAttribute("title");
		System.out.println(searchtooltip);
		
		System.out.println(exptooltip.equals(searchtooltip));
		

}
}