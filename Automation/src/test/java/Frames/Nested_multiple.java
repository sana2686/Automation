package Frames;

import java.awt.Frame;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nested_multiple {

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
			Thread.sleep(2000);
			d.switchTo().frame(0);
			Thread.sleep(2000);
			d.switchTo().frame(0);
			d.findElement(By.id("email")).sendKeys(email);
			Thread.sleep(2000);
			d.switchTo().parentFrame();
			Thread.sleep(2000);
            d.switchTo().parentFrame();
            Thread.sleep(2000);
			d.switchTo().parentFrame();
			//d.switchTo().defaultContent();
			Thread.sleep(2000);
			d.switchTo().frame(0);
			Thread.sleep(2000);
            String pass = d.findElement(By.xpath("//p[text()='Admin@1234'][1]")).getText();
            System.out.println(pass);
		    Thread.sleep(2000);
		    d.switchTo().frame(0);
			Thread.sleep(2000);
			d.switchTo().frame(1);
			d.findElement(By.id("password")).sendKeys(pass);
			Thread.sleep(2000);
			d.switchTo().defaultContent();
			d.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
			Thread.sleep(4000);
			d.quit();

			
			
		

	}

}
