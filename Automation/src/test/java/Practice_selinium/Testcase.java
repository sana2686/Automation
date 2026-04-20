package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcase {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		d.findElement(By.name("q")).sendKeys("iphone 17");
		Thread.sleep(2000);
		d.findElement(By.cssSelector("button[type='submit']")).click();
		Thread.sleep(3000);
		d.quit();
	}

}
