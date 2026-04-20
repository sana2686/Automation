package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Clear_Meyhod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		d.findElement(By.id("email")).sendKeys("sana.utti@gmail.com");
		Thread.sleep(3000);
		d.findElement(By.id("email")).clear();
		Thread.sleep(3000);
		d.quit();

	}
}
