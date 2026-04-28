package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPath {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	driver.manage().window().maximize();
	//driver.findElement(By.xpath("(//a[contains(text(),'Books')])[1]")).click();
	//enter the search strore and 
//	driver.findElement(By.xpath("//input[contains(@id,'search')]")).sendKeys("Laptop");
//	driver.findElement(By.xpath("//input[contains(@class,'button-1 search-box-button')]")).click();
	
	//starts-with
	//driver.findElement(By.xpath("(//a[starts-with(text(),'Electro')])[1]")).click();
	//subscribe text field 
	driver.findElement(By.xpath("//input[starts-with(@name,'News')]")).sendKeys("nnakhade@gmail.com");
	driver.findElement(By.xpath("//input[starts-with(@value,'Subscribe')]")).click();
	
	
}
}
