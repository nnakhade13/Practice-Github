package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//Write a script to enter data into Text field?

public class QspiderdemoappT1 {
	public static void main(String[]args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.name("name")).sendKeys("Nilam");
		driver.findElement(By.id("email")).sendKeys("nnakhade13@gmail.com");
		driver.findElement(By.id("password")).sendKeys("password@123");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
	}

}
