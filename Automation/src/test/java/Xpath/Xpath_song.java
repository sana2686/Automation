package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_song {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		Thread.sleep(2000);
		d.get("https://www.youtube.com/");
		Thread.sleep(8000);
		d.findElement(By.xpath("//div[@class='ytSearchboxComponentInputBox']")).sendKeys("telugu songs");
		Thread.sleep(7000);
		d.findElement(By.xpath("//button[@class='ytSearchboxComponentSearchButton']")).click();
		Thread.sleep(6000);
		d.findElement(By.xpath("//img[@src='https://i.ytimg.com/vi/F-KfKbCDBIk/hq720.jpg?sqp=-oaymwEnCNAFEJQDSFryq4qpAxkIARUAAIhCGAHYAQHiAQoIGBACGAY4AUAB&rs=AOn4CLDzru8r-X99dMGBb4vZdmNgs40DPw']")).click();
        Thread.sleep(5000);
        d.quit();
	}

}
