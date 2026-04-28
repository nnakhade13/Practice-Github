package selenium_basic_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_Table {
	public static void main(String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		
	    String table1 = driver.findElement(By.xpath("//td[text()='Chrome']/parent::tr/td[contains(text(),'%')]")).getText();
        System.out.println(table1);
        
        String table2 = driver.findElement(By.xpath("//p[@id='chrome-cpu']")).getText();
        System.out.println(table2);
      
        
        if(table2.contains(table1)) {
       	System.out.println("true");        
       	}else {
        	System.out.println("false");
        }
     
}
}