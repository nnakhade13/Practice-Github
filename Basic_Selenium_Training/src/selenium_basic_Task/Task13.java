package selenium_basic_Task;

import java.io.File;
import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//open Flipkart/Amazon,search mobile, add a mobile into cart, search a Nike shoe,
//add a shoe into cart, go to cart, verify your products are added or not, capture screenshot.

     public class Task13 {
    	 public static void main(String[]args) throws Exception {
    		 WebDriver driver=new ChromeDriver();
    		 driver.get("https://www.amazon.in/");
    		 driver.manage().window().maximize();
    		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    		 Thread.sleep(2000);
    		 
    		 //search mobile
    	     driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobile");
    	     driver.findElement(By.id("nav-search-submit-button")).click();
    	     driver.findElement(By.xpath("(//span[@class='a-truncate-cut'])[2]")).click();
    	     
    	    // for(String tab:driver.getWindowHandles()) {
    	    	// driver.switchTo().window(tab);
    	    // }
    	    
    	     //add a mobile into cart
    	    driver.findElement(By.xpath("(//input[@id='add-to-cart-button'])[2]")).click();
    	     Thread.sleep(2000);
    	   
    	    //clear serch text 
    	     driver.findElement(By.id("twotabsearchtextbox")).clear();
    	     //search Nike shoe
    	     driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Nike shoe");
    	     
    	          	     
    	     Thread.sleep(2000);
    	     driver.findElement(By.id("nav-search-submit-button")).click();
    	     driver.findElement(By.xpath("(//span[contains(text(),'Nike')])[2]")).click();
    	     for(String tab:driver.getWindowHandles()) {
     	    	driver.switchTo().window(tab);
    	     }
    	     //add shoe to cart
    	     driver.findElement(By.xpath("//input[@id='add-to-cart-button']")).click();
    	     Thread.sleep(2000);
    	     //go to cart
    	     driver.findElement(By.id("nav-cart")).click();
    	     
    	     //find out the count-verify it is add to cart or not
    	     int count = driver.findElements(By.xpath("//span[@id='nav-cart-count']")).size();
    	     //int count = driver.findElements(By.xpath("(//span[@class='a-size-medium sc-number-of-items'])[1]")).size();
    	     System.out.println(count);
    	     //sccreenshot
    	     TakesScreenshot ts= (TakesScreenshot)driver;
    			File srcfile= ts.getScreenshotAs(OutputType.FILE);
    			File destfile=new File("./ScreenShots/Cart.png");
    			org.openqa.selenium.io.FileHandler.copy(srcfile, destfile);
                
    	     driver.quit();
    		 
    	 }

}
