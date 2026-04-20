package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Capture_name {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		d.findElement(By.name("q")).sendKeys("iphone 17");
		Thread.sleep(3000);
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		String name = d.findElement(By.xpath("//div[text()='Apple iPhone 17 (Sage, 256 GB)']")).getText();
		System.out.println(name);
		Thread.sleep(5000);
		d.quit();
		

	}

}
