package selenium_basic_Task;


//Automate login form Open a login pageEnter valid and invalid username/password Click LoginValidate success or error message


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Task12 {
	public static void main (String[]args) throws Exception {
		WebDriver driver= new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		//valid login details
		
		driver.findElement(By.name("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
		
		//System.out.println(driver.getCurrentUrl());
		System.out.println("Logged In Successfully");
		
		driver.navigate().back();
		
		//invalid login details
		
		driver.findElement(By.id("username")).sendKeys("Student");
		driver.findElement(By.id("password")).sendKeys("Password1234");
		driver.findElement(By.id("submit")).click();
		
		String error = driver.findElement(By.id("error")).getText();
		System.out.println(error);
	}

}
