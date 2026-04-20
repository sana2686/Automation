package Practicing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class id {
	public static void main(String[] args) {
		ChromeDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		d.findElement(By.name("email")).sendKeys("abc@gmail.com");
		d.findElement(By.name("pass")).sendKeys("abc@123");
		
	}

}
