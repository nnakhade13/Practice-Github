package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task6 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://the-internet.herokuapp.com/upload");
		
		//Upload a file using sendKeys(),Navigate to file upload page Choose file Submit Verify upload success

		driver.findElement(By.id("file-upload")).sendKeys("C:\\Nilam\\SELENIUM\\TekPyNotes (3).pdf");
		driver.findElement(By.xpath("//input[@id='file-submit']")).click();
		String text = driver.findElement(By.xpath("//h3")).getText();
		System.out.println(text);
	}
}
