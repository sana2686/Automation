package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_By_Attribute {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		Thread.sleep(2000);
		d.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		d.findElement(By.name("q")).sendKeys("iphone 17");
		Thread.sleep(2000);
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		String text = d.findElement(By.xpath("//div[contains(text(),'Apple iPhone 17 (Black, 256 GB)')]")).getText();
		System.out.println( text);
		Thread.sleep(5000);
		d.quit();
		

	}

}

