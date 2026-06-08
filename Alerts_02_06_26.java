package Selenium02_06_2026;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alerts_02_06_26 {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		try {
			driver =new ChromeDriver();
			driver.get("https://the-internet.herokuapp.com/javascript_alerts");
			driver.manage().window().maximize();
			
			WebElement infoalert= driver.findElement(By.xpath("//button[@onclick = 'jsAlert()']"));
			infoalert.click();
			Alert alt = driver.switchTo().alert();
			Thread.sleep(3000);
			alt.accept();
			Thread.sleep(3000);
			
			WebElement confirmalert = driver.findElement(By.xpath("//button[@onclick = 'jsConfirm()']"));
			confirmalert.click();
			
			Alert alt1 =driver.switchTo().alert();
			Thread.sleep(3000);
			alt1.dismiss();
			
			
		}catch(Exception e){
			e.printStackTrace();
			
		}
		

	}

}
