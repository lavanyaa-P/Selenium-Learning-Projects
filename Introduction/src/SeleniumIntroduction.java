import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumIntroduction {

	public static void main(String[] args) {
		//STEP 1: Invoking browser
		
		//BrowserDriver(chromedriver.exe) --> with the help of this 3rd party website only we will be able to launch the real browser
		
		System.setProperty("webdriver.chrome.driver", "C:/Users/likit/Downloads/135.0.7049.42 chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//Here i am trying to grab the flipkart browser and getting it title
		driver.get("https://www.flipkart.com/");
		System.out.println(driver.getTitle());
		//If i want to know wch url i'm hitting to we have this getCurrentUrl
		System.out.println(driver.getCurrentUrl());
		 
		driver.quit();
	}

}
