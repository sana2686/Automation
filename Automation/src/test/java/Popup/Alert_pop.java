package Popup;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_pop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Popups']")).click();
		d.findElement(By.xpath("//section[text()='Javascript']")).click();
		//d.findElement(By.xpath("//td[text()='APPLEIPhone']/preceding-sibling::td/child::input")).click();
		//d.findElement(By.xpath("//td[text()='Levis Shirt']/preceding-sibling::td/child::input")).click();
		d.findElement(By.xpath("//td[text()='SAMSUNG Galaxy']/preceding-sibling::td/child::input")).click();
		d.findElement(By.id("deleteButton")).click();
		Thread.sleep(5000);
		Alert a = d.switchTo().alert();
		String text=a.getText();
		System.out.println(text);
		//a.accept();
		//a.dismiss();
		Thread.sleep(5000);
		d.quit();
		
		
		
		

	}

}
