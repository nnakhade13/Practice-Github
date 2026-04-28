package selenium_basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Working_with_BrowserMethods {
	
	public static void main(String[] args) throws InterruptedException {
	
		// How do we launch the chrome Browser
		
		//Crate an object of the perticular driver class(chromeDriver class)
		//ChromeDriver driver=new ChromeDriver();
		
		//Upcasting to WebDriver/Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//navigate to Url
		driver.get("https://www.google.com");
		//to print the title of the url
		String title=driver.getTitle();
		System.out.println(title);
		
		//To get current URL
		String cuurenturl=driver.getCurrentUrl();
		System.out.println(cuurenturl);
		
		// pagesource means code 
		String pagesource=driver.getPageSource();
		System.out.println(pagesource);
		
		//close the browser
		//driver.close();
		Thread.sleep(2000);
	
		//another method to navigate to a url
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);

		driver.navigate().back();
		Thread.sleep(2000);

		driver.navigate().forward();
		Thread.sleep(2000);
		
		driver.navigate().refresh();		
		
		//to maximuze the window
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//to maximize the window
				driver.manage().window().minimize();
				Thread.sleep(2000);
				
		//to maximize the window
				driver.manage().window().maximize();
				Thread.sleep(2000);		

		driver.quit();
		
		
		
	}

}
