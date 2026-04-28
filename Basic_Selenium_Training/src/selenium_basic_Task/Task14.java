package selenium_basic_Task;

//Handle JavaScript alert Click on button that triggers alert Accept, dismiss, or send text to prompt Validate alert text.

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task14 {
	public static void main (String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/alerts");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		//click on alert button and accept or dismiss
		driver.findElement(By.id("alertButton")).click();
		Thread.sleep(2000);
		Alert alert = driver.switchTo().alert();
		System.out.println(alert.getText());
		Thread.sleep(2000);
		alert.accept();
		//alert.dismiss();
		
		Thread.sleep(2000);
		//prompt validation
		driver.findElement(By.id("promtButton")).click();
		Alert promptbtn=driver.switchTo().alert();
		Thread.sleep(2000);
		System.out.println(promptbtn.getText());
		promptbtn.sendKeys("Nilam");
		promptbtn.accept();
		
		
		
		
	}

}
