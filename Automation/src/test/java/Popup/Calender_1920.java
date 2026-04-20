package Popup;

import java.time.Duration;
import java.util.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender_1920 {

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
        d.findElement(By.xpath("//button[@class='rmdp-arrow-container rmdp-left ']")).click();
        d.findElement(By.xpath("//button[@class='rmdp-arrow-container rmdp-left ']")).click();
        d.findElement(By.xpath("//button[@class='rmdp-arrow-container rmdp-left ']")).click();
        d.findElement(By.xpath("//button[@class='rmdp-arrow-container rmdp-left ']")).click();
        d.findElement(By.xpath("//button[@class='rmdp-arrow-container rmdp-left ']")).click();
        d.findElement(By.xpath("//button[@class='rmdp-arrow-container rmdp-left ']")).click();
        d.findElement(By.xpath("//button[@class='rmdp-arrow-container rmdp-left ']")).click();
        d.findElement(By.xpath("//button[@class='rmdp-arrow-container rmdp-left ']")).click();
        d.findElement(By.xpath("//span[text()='1920']")).click();
        d.findElement(By.xpath("//div[@class='rmdp-header-values']/child::span[text()='February']")).click();
        d.findElement(By.xpath("//div[@class='rmdp-day rmdp-selected']/child::span[text()='February']")).click();
        d.findElement(By.xpath("//span[text()='12']")).click();
        Thread.sleep(5000);
        d.close();
	}

}
