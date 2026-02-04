package com.amazon;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AmazonTests {

	public static void main(String[] args) throws InterruptedException{
		
		    System.out.println("START");
		    
		    WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			driver.get("https://www.amazon.in/");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
			
			    Thread.sleep(3000);
			    String title = driver.getTitle();
			    System.out.println(title);
			    
		        if (title.contains("Online")) {
		            System.out.println("Amazon home page loaded");
		        } else {
		            System.out.println("Amazon home page not loaded");
		        }
		        
		        WebElement search = driver.findElement(By.xpath("//input[@role='searchbox' and @placeholder='Search Amazon.in']"));
		        search.click();
//			driver.close();
//			System.out.println("END");
	}

}
