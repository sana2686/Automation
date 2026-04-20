package Popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender_popup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        d.manage().window().maximize();
        d.get("https://renew.careinsurance.com/");
        d.findElement(By.id("policyNumber")).sendKeys("abc@123");
        Thread.sleep(3000);
        d.findElement(By.id("dob")).click();
        Thread.sleep(3000);
        d.findElement(By.xpath("//div[@class='rmdp-header-values']/child::span[text()='2026']")).click();
        Thread.sleep(3000);
        d.findElement(By.xpath("//button[@class='rmdp-arrow-container rmdp-left ']")).click();
        
        d.findElement(By.xpath("//span[text()='2012']")).click();
        d.findElement(By.xpath("//span[text()='March']")).click();
        d.findElement(By.xpath("//span[text()='June']")).click();
        d.findElement(By.xpath("//span[text()='12']")).click();
        Thread.sleep(5000);
        d.quit();
              
        
        

	}

}
