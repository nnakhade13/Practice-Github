package selenium_basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_findelements {
		
		public static void main(String[] args) throws InterruptedException {
			
			WebDriver driver= new ChromeDriver();
			driver.get("https://demowebshop.tricentis.com/");
			driver.manage().window().maximize();
			
			//working with findelements:list all the links on the webpage
		    List<WebElement> links = driver.findElements(By.xpath("//a"));
		    
//		    //Iterate over the collection of links
//		    for(int i=0;i<=links.size()-1;i++) {
//		    	String linktext=links.get(i).getText();
//		    	System.out.println(linktext);
//		    }
		    // Iterate on the list of links
//		    for(WebElement element :links) {
//		    	String url= element.getAttribute("href");
//		    	System.out.println(url);
//		    }

		    //tale the radio buttons
		    List<WebElement> radio_btn = driver.findElements(By.xpath("//input[@type='radio']"));
		    
		    // iterate
		    for(WebElement element:radio_btn) {
		    	Thread.sleep(2000);
		    	element.click();
		    	System.out.println(element.isSelected());
		    }
		    driver.close();
	}

}
