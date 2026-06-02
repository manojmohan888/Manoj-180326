package SeleniumWebDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TutorialLogin01_06 {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		try {
			driver =new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			driver.get("https://www.tutorialspoint.com/selenium/practice/login.php");
			driver.manage().window().maximize();
			WebElement email = driver.findElement(By.xpath("//input[@name ='email']"));
			email.sendKeys("manojmohan88@gmail.com");
			WebElement password = driver.findElement(By.xpath("//input[@name = 'password']"));
			password.sendKeys("password");
			WebElement login = driver.findElement(By.xpath("//input[@type = 'submit']"));
			login.click();
			
		}
		catch (Exception e){
			e.printStackTrace();
		}
		

	}

}
