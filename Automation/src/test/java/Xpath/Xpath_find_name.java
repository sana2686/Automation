package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_find_name {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		d.findElement(By.name("q")).sendKeys("iphone 17");
		Thread.sleep(5000);
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		String name = d.findElement(By.xpath("//div[text()='Apple iPhone 17 (Black, 256 GB)']")).getText();
		System.out.println(name);
		Thread.sleep(5000);
		d.quit();
		
	}

}
