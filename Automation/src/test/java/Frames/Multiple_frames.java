package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Popup.parent_window_id;

public class Multiple_frames {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Frames']")).click();
		d.findElement(By.xpath("//section[text()='iframes']")).click();
		d.findElement(By.xpath("//a[text()='Multiple iframe']")).click();
		Thread.sleep(3000);
		d.switchTo().frame(0);
		d.findElement(By.id("email")).sendKeys("abc@gmail.com");
		d.findElement(By.id("password")).sendKeys("sana123");
		d.findElement(By.id("confirm-password")).sendKeys("sana123");
		Thread.sleep(3000);
		d.switchTo().parentFrame();
		Thread.sleep(3000);
		d.switchTo().frame(1);
		d.findElement(By.id("username")).sendKeys("saraswathi");
		d.findElement(By.id("password")).sendKeys("sana123");
		Thread.sleep(3000);
		d.quit();
		
		

	}

}
