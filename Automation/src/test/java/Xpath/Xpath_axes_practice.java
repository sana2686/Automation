package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_axes_practice {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.myntra.com/");
		d.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys("car for kid");
		d.findElement(By.xpath("//a[@class='desktop-submit']")).click();
	}

}
