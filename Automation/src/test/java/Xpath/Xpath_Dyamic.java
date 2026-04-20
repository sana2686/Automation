package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Dyamic {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		Thread.sleep(3000);
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		d.findElement(By.xpath("//section[text()='Web Table']")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//a[text()='Dynamic Web Table']")).click();
		Thread.sleep(3000);
		String price = d.findElement(By.xpath("//th[text()='Samsung Galaxy']/../td[4]")).getText();
		System.out.println(price);
		Thread.sleep(3000);
		d.quit();
		




	}

}
