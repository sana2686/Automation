package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Attribute {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		d.findElement(By.name("q"));
		
		//d.findElement(By.linkText("Log in")).click();
		Thread.sleep(200);
		d.findElement(By.xpath("//input[@value='Search']")).click();
		//d.findElement(By.xpath("//input[@value='Log in']")).click();
		Thread.sleep(5000);
		d.quit();
		
		

	}

}
