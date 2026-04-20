package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_contains {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		d.findElement(By.name("q")).sendKeys("hp laptop");
		Thread.sleep(3000);
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(5000);
		String productname = d.findElement(By.xpath("//div[contains(text(),'HP 15 Intel Co')]")).getText();
		System.out.println(productname);
		Thread.sleep(3000);
		d.quit();
	}

}
