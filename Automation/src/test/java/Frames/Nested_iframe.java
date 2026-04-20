package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nested_iframe {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Frames']")).click();
		d.findElement(By.xpath("//section[text()='iframes']")).click();
		d.findElement(By.xpath("//a[text()='Nested iframe']")).click();
		Thread.sleep(3000);
		d.switchTo().frame(0);
		Thread.sleep(4000);
		String email = d.findElement(By.xpath("//p[text()='Admin@gmail.com']")).getText();
		String defaultpassword = d.findElement(By.xpath("(//p[text()='Admin@1234'])[1]")).getText();
		String conformpassword = d.findElement(By.xpath("(//p[text()='Admin@1234'])[2]")).getText();
		Thread.sleep(3000);
		d.switchTo().frame(0);
		d.findElement(By.id("email")).sendKeys(email);
		d.findElement(By.id("password")).sendKeys(defaultpassword);
		d.findElement(By.id("confirm-password")).sendKeys(conformpassword);
		Thread.sleep(5000);
		d.quit();
		
		
		

	}

}
