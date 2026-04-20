package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_frame {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Frames']")).click();
		d.findElement(By.xpath("//section[text()='iframes']")).click();
		Thread.sleep(3000);
		d.switchTo().frame(0);
		d.findElement(By.id("username")).sendKeys("abc@gmail.com");
		d.findElement(By.id("password")).sendKeys("abc123");
		d.findElement(By.id("submitButton")).click();
		d.switchTo().parentFrame();
		d.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		Thread.sleep(3000);
		d.quit();
		

	}

}
