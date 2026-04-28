package selenium_basic_Task;

import java.io.File;


import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Clinique {

	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.clinique.com/");
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		WebElement bag_icon = driver.findElement(By.xpath("//*[name()='svg' and @aria-labelledby=\"gnav-cart-icon\"]"));
		
         //System.out.println(bag_icon);
         File temp=bag_icon.getScreenshotAs(OutputType.FILE);
         String iconname= bag_icon.getText();
         System.out.println(iconname);
         File perman= new File("./ScreenShots"+iconname);
         Thread.sleep(2000);
         FileHandler.copy(temp, perman);
        		 
         
}
}