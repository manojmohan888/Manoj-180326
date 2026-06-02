package SeleniumWebDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RegisterTutorial01_06 {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		
		try {
			
			driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			driver.get("https://www.tutorialspoint.com/selenium/practice/register.php");
			driver.manage().window().maximize();
			WebElement firstname = driver.findElement(By.xpath("//input[@name='firstname']"));
			firstname.sendKeys("Manoj");
			WebElement lastname = driver.findElement(By.xpath("//input[@name='lastname']"));
			lastname.sendKeys("Mohan");
			WebElement username = driver.findElement(By.xpath("//input[@name ='username']"));
			username.sendKeys("manojmohan88");
			WebElement password = driver.findElement(By.xpath("//input[@name = 'password']"));
			password.sendKeys("Password");
			WebElement register = driver.findElement(By.xpath("//input[@type = 'submit']"));
			register.click();
			
		}
		catch (Exception e){
			e.printStackTrace();
		}

	}

}
