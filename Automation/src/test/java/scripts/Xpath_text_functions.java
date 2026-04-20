package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_text_functions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.amazon.in/");
		Thread.sleep(5000);
		d.findElement(By.xpath("//input[@autocomplete='off']")).sendKeys("hp laptop");
		Thread.sleep(5000);
		d.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(5000);
    	String text = d.findElement(By.xpath("//span[contains(text(),'14s')]")).getText();           //span[contains(text(),'2 Pro 2025 (New Launch) | 8GB RAM, 128GB UFS Storage | 14.1-Inch FHD IPS Display | 14 Hours Battery | MediaTek Helio G99 | Android 15 (PrimeOS 3.0) | Backlit Keyboard | in-Built AI (Gra')]")).getText();
		System.out.println(text);
		Thread.sleep(3000);
		d.quit();






	}

}
