package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_By_independent {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		Thread.sleep(6000);
		d.findElement(By.xpath("//input[@type='text']")).sendKeys("iphone 17");
		Thread.sleep(8000);
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		String text = d.findElement(By.xpath("//div[text()='Apple iPhone 17 (Black, 256 GB)']/../../../div[3]/div[2]/div[1]/div[1]/div")).getText();
		System.out.println(text);
		Thread.sleep(3000);
		d.quit();
	}

}
