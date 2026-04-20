package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Id {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		d.findElement(By.id("email")).sendKeys("sana.utti@gmail.com");
		d.findElement(By.id("pass")).sendKeys("sana2686");
		d.findElement(By.name("login")).click();
		Thread.sleep(3000);
	   d.quit();

	}

}
