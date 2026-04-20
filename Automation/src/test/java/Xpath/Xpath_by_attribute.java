package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_by_attribute {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.amazon.in/");
		Thread.sleep(5000);
		d.findElement(By.xpath("//input[@autocomplete='off']")).sendKeys("iphone 17");
		Thread.sleep(5000);
		d.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(8000);
    	String text = d.findElement(By.xpath("//span[contains(text(),'iPhone 17 Pro M')]")).getText();
		System.out.println(text);
		Thread.sleep(5000);
		d.quit();
	}

}
