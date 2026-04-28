package selenium_basic_Task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Task4 {
	public static void main(String[] args) throws Exception {
		
		//Fill and submit form
//		Fill all text fields, select radio/checkbox/dropdowns
//		Submit the form
//		Validate confirmation message
//		URL : https://www.techlistic.com/p/selenium-practice-form.html
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.techlistic.com/p/selenium-practice-form.html");
		
		// driver.manage().window().setSize(new Dimension(1552, 840));
		 
		driver.findElement(By.name("firstname")).sendKeys("Nilam");
		driver.findElement(By.name("lastname")).sendKeys("akhade");

		driver.findElement(By.id("sex-1")).click();
		
		driver.findElement(By.id("exp-3")).click();
		
		driver.findElement(By.id("datepicker")).sendKeys("17-03-2026");
		
		driver.findElement(By.id("profession-0")).click();
	
		driver.findElement(By.id("tool-0")).click();
		Thread.sleep(2000);
		WebElement con = driver.findElement(By.name("continents"));
		Select obje1=new Select(con);
		obje1.selectByVisibleText("Europe");
		WebElement command = driver.findElement(By.id("selenium_commands"));
		Select obj2=new Select(command);
		obj2.selectByVisibleText("Browser Commands");
		
		
		driver.findElement(By.id("submit")).click();
		driver.quit();
		
	}

}
