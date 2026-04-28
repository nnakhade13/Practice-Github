package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_webElements_Method {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	driver.manage().window().maximize();
	Thread.sleep(2000);
	//webelment methods actions methods
//	driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
//	Thread.sleep(2000);
//	driver.findElement(By.id("small-searchterms")).clear();
//	Thread.sleep(2000);
//	driver.findElement(By.id("small-searchterms")).sendKeys("books");
//	
//	driver.findElement(By.xpath("//input[@type='submit']")).click();
	
	//webelement getters 
//	String text = driver.findElement(By.linkText("Register")).getText();
//	System.out.println(text);
//	
//	driver.findElement(By.id("small-searchterms")).sendKeys("Books");
//	driver.findElement(By.xpath("//input[@type='submit']")).click();
//	Thread.sleep(2000);
//	//get the text from the search page.
//	String searchpage_text=driver.findElement(By.xpath("//h1[text()='Search']")).getText();
//	System.out.println("the tsxt displayed is"+searchpage_text);
	
	//get attribute value-subxcribe button
 String subscribe_value=driver.findElement(By.id("newsletter-subscribe-button")).getAttribute("value");
 System.out.println(subscribe_value);
// //get the value-search store
String text_field_value = driver.findElement(By.id("small-searchterms")).getAttribute("value");
System.out.println(text_field_value);

driver.findElement(By.id("small-searchterms")).sendKeys("books");
String text_field_value1 = driver.findElement(By.id("small-searchterms")).getAttribute("value");
System.out.println(text_field_value1);
	
	//get cssvalue
//	 String register_link_val=driver.findElement(By.linkText("Register")).getCssValue("color");
//     System.out.println(register_link_val);
//     String register_link_value=driver.findElement(By.linkText("Register")).getCssValue("font-size");
//     System.out.println(register_link_value);
     
}
}
