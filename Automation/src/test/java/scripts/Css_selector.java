package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Css_selector {

	public static void main(String[] args) throws InterruptedException {
		WebDriver Driver=new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		Driver.findElement(By.name("q")).sendKeys("cycle");   //By.cssSelector("input[name='q']")).sendKeys("iphone")
		Thread.sleep(8000);
		Driver.findElement(By.cssSelector("button[type='submit'")).click();
		Thread.sleep(5000);
		Driver.close();
		
		
		

	}

}
