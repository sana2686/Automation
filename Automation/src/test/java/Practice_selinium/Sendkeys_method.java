package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sendkeys_method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.instagram.com/");
		d.findElement(By.name("email")).sendKeys("saraswathi");
		Thread.sleep(3000);
		d.quit();
		
	}

}
