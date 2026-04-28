package selenium_basic_Task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class QspiderdemoappT2 {
	public static void main(String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/login?scenario=2");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	    driver.findElement(By.xpath("//input[@type='email']")).sendKeys("nnakhade13@gmail.com");
	     Thread.sleep(2000);
	     driver.findElement(By.xpath("//input[@type='password']")).sendKeys("password@123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	}

}
