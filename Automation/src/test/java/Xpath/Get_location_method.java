package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_location_method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.zomato.com/");
		int loc = d.findElement(By.xpath("//img[@class='h-8 w-auto lg:h-8 xl:h-10 2xl:h-14']")).getLocation().getX();
		int locy = d.findElement(By.xpath("//img[@class='h-8 w-auto lg:h-8 xl:h-10 2xl:h-14']")).getLocation().getY();
		System.out.println(loc);
		System.out.println(locy);
		Thread.sleep(3000);
		d.quit();
		


	}

}
