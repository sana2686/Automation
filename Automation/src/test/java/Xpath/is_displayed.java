package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class is_displayed{

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.instagram.com/");
		boolean result = d.findElement(By.xpath("(//div[@role='none'])[1]")).isDisplayed();
		//System.out.println(result);
		if(result==true) {
			System.out.println("element is enabled");
		}
		else {
			System.out.println("element is disabled");

		}
		
		Thread.sleep(3000);
		d.quit();
		
		

	}

}
