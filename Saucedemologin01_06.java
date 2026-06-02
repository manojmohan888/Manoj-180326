package SeleniumWebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Saucedemologin01_06 {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		
		try {
			driver =new ChromeDriver();
			driver.get("https://www.saucedemo.com/");
			driver.manage().window().maximize();
			
			
			WebElement username = driver.findElement(By.name("user-name"));
			username.sendKeys("standard_user");
			WebElement password = driver.findElement(By.name("password"));
			password.sendKeys("secret_sauce");
			WebElement login = driver.findElement(By.xpath("//input[@type ='submit']"));
			login.click();
			

	}catch (Exception e) {
		e.printStackTrace();
	}
		}
	

}
