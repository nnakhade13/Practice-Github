package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verification_methods {
	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		//verification methods-isenabled,is displayed,is selected
		//is disply method-if search feild is present then we are entering the value using sendkeys.
		if(driver.findElement(By.id("small-searchterms")).isDisplayed()){
		driver.findElement(By.id("small-searchterms")).sendKeys("laptop");
		
		//check if the search button is enabled then it will click
//		if(driver.findElement(By.xpath("//input[@type='submit']")).isEnabled()) {
//			driver.findElement(By.xpath("//input[@type='submit']")).click();
		//}
		
		//check if the radio button -excellent is checked and selected or not
		driver.findElement(By.id("pollanswers-1")).click();
		//verify if the radio button is selected 
		if(driver.findElement(By.id("pollanswers-1")).isSelected()) {
			System.out.println("the radio button is selected successfully");
		}
	}

}
}