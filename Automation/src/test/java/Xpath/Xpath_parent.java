package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_parent {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		d.findElement(By.name("q")).sendKeys("iphone 17");
		d.findElement(By.xpath("//button[@type='submit']")).click();
		String price = d.findElement(By.xpath("//div[text()='Apple iPhone 17 (Lavender, 256 GB)']/parent::div/parent::div/parent::a/child::div[@class='ZFwe0M row']/child::div[@class='col col-5-12 mao5dl']/child::div[@class='oFEPlD']/child::div/child::div")).getText();
		System.out.println("iphone cost is :"+ price);
		Thread.sleep(3000);
		d.quit();
		
	

	}

}
