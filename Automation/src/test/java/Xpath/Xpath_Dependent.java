package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Dependent {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		Thread.sleep(3000);
		d.get("https://www.amazon.in/");
		Thread.sleep(3000);
		d.findElement(By.id("twotabsearchtextbox")).sendKeys("car");
		Thread.sleep(3000);
		d.findElement(By.id("nav-search-submit-button")).click();
		d.findElement(By.xpath("(//span[text()='popsugar Off Roader Rechargeable Remote Control Car | RC Car Monster Truck | 4 Headlight Modes | Lithium Battery | C-Type Charging | 2.4GHz Remote Controller | Made in India, Red'])[1]")).click();
		String text = d.findElement(By.xpath("(//span[@class='a-price-whole'])[7]")).getText();
		System.out.println(text);
		Thread.sleep(3000);
		d.quit();
	}

}
