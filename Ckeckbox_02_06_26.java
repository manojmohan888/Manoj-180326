package Selenium02_06_2026;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Ckeckbox_02_06_26 {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		
		try {
			
			driver =new ChromeDriver();
			driver.get("https://rahulshettyacademy.com/AutomationPractice/");
			driver.manage().window().maximize();
			Thread.sleep(2000);
			
			//WebElement checkbox = driver.findElement(By.id("checkBoxOption2"));
			//checkbox.click();
			List<WebElement>checkboxes = driver.findElements(By.xpath("//input[@type ='checkbox']"));
			int count =checkboxes.size();
			
			System.out.println("Number of checkboxes : " + count);
			Thread.sleep(3000);
			for (int i = 0; i < count; i++) {
				checkboxes.get(i).click();
	
				Thread.sleep(1000);
				String Checkboxtext =checkboxes.get(i).getText();
				System.out.println("checkbox " + (i+1)  + ":" + Checkboxtext);
			}
			
			WebElement radiobutton = driver.findElement(By.xpath("//input[@value='radio3']"));
			radiobutton.click();
			
		}catch(Exception e){
			e.printStackTrace();
			
		}
	}

}
