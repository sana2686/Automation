package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demowebshop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demowebshop.tricentis.com/");
		d.findElement(By.linkText("Log in")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(2000);
		d.quit();
		

	}

}
