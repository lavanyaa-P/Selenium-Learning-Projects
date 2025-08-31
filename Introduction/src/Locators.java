import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		//System.setProperty("webdriver.chrome.driver", "C:/Users/likit/Downloads/135.0.7049.42 chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//Here i'm defining the implicitlyWait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://rahulshettyacademy.com/locatorspractice");	
		driver.findElement(By.id("inputUsername")).sendKeys("Lavanya");
		driver.findElement(By.name("inputPassword")).sendKeys("Lavanya");
		driver.findElement(By.className("signInBtn")).click();
		
		//Here i am using CSS selectors and to get the text we use the getText() method
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		
		
		}

}
