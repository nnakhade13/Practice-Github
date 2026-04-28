package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Working_with_Relative_loc {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//searchfield text box -toLeftOFF
		//driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(By.xpath("//input[@type='submit']"))).sendKeys("mobiles");	
     //  Search buuton is the right of searchfield click on search button.
	//driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(By.id("small-searchterms"))).click();
		
		
		//above method used in  excellent radio button
//		driver.findElement(RelativeLocator.with(By.name("pollanswers-1")).above(By.id("pollanswers-2"))).click();
//		Thread.sleep(2000);

		//below ()-good radio button
		//driver.findElement(RelativeLocator.with(By.id("pollanswers-2")).below(By.id("pollanswers-1"))).click();
		//near()-register link  near to login
		driver.findElement(RelativeLocator.with(By.tagName("a")).near(By.linkText("Log in"))).click();
}
}