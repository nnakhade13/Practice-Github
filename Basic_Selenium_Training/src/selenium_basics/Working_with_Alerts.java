package selenium_basics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_Alerts {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		//click on search button without entering search text field
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(2000);

		//alert handled
		//alert will be triggered then we will handle it
		Alert alert = driver.switchTo().alert();
		alert.accept();
        System.out.println("alert handled successfully");
        
        driver.findElement(By.id("small-searchterms")).sendKeys("alert was handled");
}
}