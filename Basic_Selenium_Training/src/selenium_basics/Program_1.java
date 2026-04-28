package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_1 {
	public static void main(String[] args) {
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		//click on register link
		driver.findElement(By.linkText("Register")).click();
		//enter details on register page
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.name("FirstName")).sendKeys("Nilam");
		driver.findElement(By.name("LastName")).sendKeys("Akhade");
		driver.findElement(By.name("Email")).sendKeys("nnakhade@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Nilam@123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Nilam@123");
		//click on register button
		driver.findElement(By.id("register-button")).click();
		//close the browser
		driver.quit();		
		
	}

}
