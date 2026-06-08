package Selenium02_06_2026;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Waits_02_06_26 {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		try {
			
		
		driver =new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(2));
		WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
		Wait <WebDriver>wait = new WebDriverWait(driver,Duration.ofSeconds(2));
		wait.until(d ->username.isDisplayed());
		username.sendKeys("Admin");
		WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
		
		Wait<WebDriver>wait1 = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(2))
				.pollingEvery(Duration.ofMillis(200))
				.ignoring(ElementNotInteractableException.class);
		wait.until(d ->{
			password.sendKeys("admin123");
			return true;
		});
		
		//password.sendKeys("admin123");
		WebElement login =driver.findElement(By.xpath("//button[@type='submit']"));
		login.click();
		
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
