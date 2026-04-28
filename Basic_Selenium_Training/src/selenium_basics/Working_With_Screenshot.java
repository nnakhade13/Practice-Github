package selenium_basics;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Working_With_Screenshot {
	public static void main(String[] args) throws IOException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		//typecasting
		TakesScreenshot ts = (TakesScreenshot)driver;
		//temporary location
		File Srcfile = ts.getScreenshotAs(OutputType.FILE);
		
		//destination file
		File destfile=new File("./ScreenShots/Homepage.png");
		
		FileHandler.copy(Srcfile, destfile);
		System.out.println("Homepage launched");
		
		//some searchtext
		driver.findElement(By.id("small-searchterms")).sendKeys("mobile");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		//screenshot after clicking on search
		
		File src= ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./ScreenShots/SearchPage.png");
		FileHandler.copy(src, dest);
		
		driver.close();
		
     
		
		
	}

}
