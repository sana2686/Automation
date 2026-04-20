package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Is_Enable_is_disable_method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		boolean result = d.findElement(By.name("login")).isEnabled();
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
