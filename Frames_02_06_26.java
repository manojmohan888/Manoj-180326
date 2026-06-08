package Selenium02_06_2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Frames_02_06_26 {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		try {
			driver =new ChromeDriver();
			driver.get("https://jqueryui.com/checkboxradio/");
			driver.manage().window().maximize();
			Thread.sleep(2000);
			WebElement frame =driver.findElement(By.className("demo-frame"));
			driver.switchTo().frame(frame);
			
			WebElement radio = driver.findElement(By.xpath("//label[normalize-space()='Paris']"));
			radio.click();
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
