package SeleniumWebDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PriorityTest02_06_26 {
	public static WebDriver driver;
	
	@Test(priority =1)
	public void test1() {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		
		
			driver =new ChromeDriver();
			driver.get("https://www.saucedemo.com/");
			driver.manage().window().maximize();
			
			
			/*WebElement username = driver.findElement(By.name("user-name"));
			username.sendKeys("standard_user");
			WebElement password = driver.findElement(By.name("password"));
			password.sendKeys("secret_sauce");
			WebElement login = driver.findElement(By.xpath("//input[@type ='submit']"));
			login.click();
			System.out.println("Successfully login");*/
			
	}
	

@Test(priority =2)
public void test2() {
	// TODO Auto-generated method stub
	WebDriverManager.chromedriver().setup();
	
	
		driver =new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		
		WebElement username = driver.findElement(By.name("user-name"));
		username.sendKeys("standard_user");
		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys("secret_sauce");
		WebElement login = driver.findElement(By.xpath("//input[@type ='submit']"));
		login.click();
		System.out.println("Successfully login");
		
}

		@Test(priority =3)
		public void test3() {
			// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
	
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
		@Test(enabled = false)
		public void test4() {
			// TODO Auto-generated method stub
			WebDriverManager.chromedriver().setup();
			
			
				driver =new ChromeDriver();
				driver.get("https://www.saucedemo.com/");
				driver.manage().window().maximize();
				
				
				WebElement username = driver.findElement(By.name("user-name"));
				username.sendKeys("standard_user");
				WebElement password = driver.findElement(By.name("password"));
				password.sendKeys("secret_sauce");
				WebElement login = driver.findElement(By.xpath("//input[@type ='submit']"));
				login.click();
				System.out.println("Successfully login");
				
		}}

