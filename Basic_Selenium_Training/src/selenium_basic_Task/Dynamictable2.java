package selenium_basic_Task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamictable2 {
	public static void main(String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		
	   String table1 = driver.findElement(By.xpath("//td[text()='Chrome']/following-sibling::td[2]")).getText();
        System.out.println(table1);
        
        //String table2 = driver.findElement(By.xpath("//p[contains(text(),'Chrome CPU')]")).getText();
       // System.out.println(table2);
        
        
        List<WebElement> rows = driver.findElements(By.xpath("//table//tr"));
        for(WebElement row:rows) {
        	 
			 if(row.getText().contains("Chrome")) {
        	 String value = driver.findElement(By.xpath("./td[3]")).getText();
        	        	System.out.println("Chrome CPU:"+ value);
			 }
}
}
}