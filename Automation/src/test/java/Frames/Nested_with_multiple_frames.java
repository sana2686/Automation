package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Practice_selinium.Sendkeys_method;

public class Nested_with_multiple_frames {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Frames']")).click();
		d.findElement(By.xpath("//section[text()='iframes']")).click();
		d.findElement(By.xpath("//a[text()='Nested with Multiple iframe']")).click();
		Thread.sleep(2000);
		d.switchTo().frame(0);
		String email = d.findElement(By.xpath("//p[text()='Admin@gmail.com']")).getText();
		System.out.println(email);
		String defaultpassword = d.findElement(By.xpath("//p[text()='Admin@1234'][1]")).getText();
		System.out.println(defaultpassword);
		String conformpassword = d.findElement(By.xpath("//p[text()='Admin@1234'][2]")).getText();
		System.out.println(conformpassword);
		d.switchTo().frame(0);
		Thread.sleep(2000);
		d.switchTo().frame(0);
		d.findElement(By.id("email")).sendKeys(email);
		Thread.sleep(3000);
		d.switchTo().parentFrame();
		Thread.sleep(3000);
		d.switchTo().frame(1);
		d.findElement(By.id("password")).sendKeys(defaultpassword);
		Thread.sleep(3000);
		d.switchTo().parentFrame();
		Thread.sleep(3000);
		d.switchTo().frame(2);
		d.findElement(By.id("confirm")).sendKeys(conformpassword);
		Thread.sleep(3000);
		d.switchTo().parentFrame();
		Thread.sleep(3000);
		d.switchTo().frame(3);
		d.findElement(By.id("submitButton")).click();
		Thread.sleep(5000);
		d.switchTo().defaultContent();
		d.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		Thread.sleep(5000);
		
         d.quit();

	}

}
