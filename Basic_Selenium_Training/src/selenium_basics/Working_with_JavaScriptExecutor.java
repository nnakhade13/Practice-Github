package selenium_basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_JavaScriptExecutor {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		//typecasting of Javascript executor
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("document.getElementById('small-searchterms').value='Mobiles'");
		WebElement searchbtn = driver.findElement(By.xpath("//input[@type='submit']"));
		js.executeScript("arguments[0]",searchbtn);
		
		driver.quit();
		
		
	}
	

}
