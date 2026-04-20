package Practicing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigate {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.navigate().to("file:///C:/Users/admin/Desktop/creating_code_instagram.html");
		d.findElement(By.id("yt")).click();
		Thread.sleep(3000);
		d.navigate().back();
		Thread.sleep(3000);
		d.findElement(By.id("ig")).click();
		Thread.sleep(3000);
		d.navigate().back();
		Thread.sleep(3000);
		d.navigate().forward();
		Thread.sleep(3000);
		d.navigate().refresh();
		Thread.sleep(3000);
		d.close();

		
		
		
		
		

	}

}
