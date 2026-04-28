package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Working_with_select_Class {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
        //clicks on book link
		driver.findElement(By.partialLinkText("Books")).click();
		Thread.sleep(2000);
		
		//sort by position
		WebElement sort=driver.findElement(By.id("products-orderby"));
		Select objsel=new Select(sort);
		objsel.selectByVisibleText("Price: Low to High");
	    Thread.sleep(2000);
		
		//display dropdown
		WebElement display = driver.findElement(By.id("products-pagesize"));
		Select objsel2=new Select(display);
		objsel2.selectByVisibleText("12");
		Thread.sleep(2000);
		
		//view dropdown
		WebElement view = driver.findElement(By.id("products-viewmode"));
		Select objsel3 = new Select(view);
		objsel3.selectByIndex(1);		
		
		
		
}
}