package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_By_indexing {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.myntra.com/");
		Thread.sleep(3000);
		d.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys("tshirt for men");
		d.findElement(By.xpath("//span[@class='myntraweb-sprite desktop-iconSearch sprites-search']")).click();
		d.findElement(By.xpath("(//label[@class='vertical-filters-label common-customCheckbox'])[1]")).click();
		String text = d.findElement(By.xpath("(//h3[@class='product-brand'])[3]")).getText();
		System.out.println(text);
		Thread.sleep(3000);
		d.quit();
		

	}

}
