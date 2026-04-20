package Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_size_facebook {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		int height = d.findElement(By.id("email")).getSize().getHeight();
		int width = d.findElement(By.id("email")).getSize().getWidth();
		System.out.println(height);
		System.out.println(width);
		Thread.sleep(3000);
		d.quit();
		
		
	}

}
