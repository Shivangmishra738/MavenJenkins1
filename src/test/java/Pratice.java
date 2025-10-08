import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pratice {

	public static void main(String[] args) {
// login
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.partialLinkText("UI Testing Concepts")).click();
		
//		Register
		
		driver.findElement(By.id("name")).sendKeys("Shivang123");
		driver.findElement(By.id("email")).sendKeys("Shivang123@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Shivang@123");
		 WebElement registerBtn = driver.findElement(By.xpath("//button[text()='Register']"));

	        // Click on it
	        registerBtn.click();
	        
	        

		
		
		
		
		
		driver.close();
		
		
		
		
	}

}
