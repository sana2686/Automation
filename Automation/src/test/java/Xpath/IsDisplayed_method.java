package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayed_method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		boolean result = d.findElement(By.xpath("//img[@class='fb_logo _8ilh img']")).isDisplayed();
		//System.out.println(result);
		if(result==true) {
			System.out.println("logo is displayed");
		}
		else {
			System.out.println("logo is not displayed");
		}
		Thread.sleep(3000);
		d.quit();

	}

}
