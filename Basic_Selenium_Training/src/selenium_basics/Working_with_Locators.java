package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_Locators {
	public static void main(String[] args) {
		//launch the chrome browser
		WebDriver driver= new ChromeDriver();
		
		//navigate the url
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		 //Name LOCATOR	-enter the text in search text field 	 
	//WebElement searchfield=driver.findElement(By.name("q"));
//	searchfield.sendKeys("Mobiles");
	
	//by using id locator
	//driver.findElement(By.id("small-searchterms")).sendKeys("Mobiles");
	
	//linkText Locator-click on Register link
	//driver.findElement(By.linkText("Register")).click();
	//click on Login Link
	//driver.findElement(By.linkText("Log in")).click();
	
	//PartialLinkText-click on shopping cart link
	//driver.findElement(By.partialLinkText("Shopping")).click();
	
	//driver.findElement(By.partialLinkText("cart")).click();
	
	//driver.findElement(By.partialLinkText("opp")).click();
	
	//TagName Locator-Enter text in subscibe text filed
	//driver.findElement(By.id("newsletter-email")).sendKeys("test@123.com");
    //ClassName Locator-Enter in search text field 
	//driver.findElement(By.className("search-box-text")).sendKeys("Laptops");

   //CSS SELECTOT-
		//driver.findElement(By.cssSelector("input[id='small-searchterms']")).sendKeys("Computers");
		//driver.findElement(By.cssSelector("input[class='button-1 search-box-button']")).click();
		//Another way to writing the css selector-
				
				//by id
		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("computer");
		//by class
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
	
		
		
	
	}

}
