package selenium_basics;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Working_with_Screenshot_WebElement {
	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		//screenshot on WebElement-search textfield
		WebElement searchtxt=driver.findElement(By.id("small-searchterms"));
		searchtxt.sendKeys("mobile");
		
		//typecasting
		TakesScreenshot ts= (TakesScreenshot)driver;
		File srcfile= searchtxt.getScreenshotAs(OutputType.FILE);
		File destfile=new File("./ScreenShots/Searchfieldtex.png");
		FileHandler.copy(srcfile, destfile);
		
		System.out.println("Searchfield on the webelement is successful");
		
		WebElement searchbtn=driver.findElement(By.xpath("//input[@type='submit']"));
		File src=searchbtn.getScreenshotAs(OutputType.FILE);
		File dest=new File("./ScreenShots/SearchBtn.png");
		FileHandler.copy(src, dest);
		
		driver.close();
			 
	}

}
