package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo_Browser {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("file:///C:/Users/admin/Desktop/creating_code_instagram.html");
		d.findElement(By.id("yt")).click();
		d.navigate().back();
		d.findElement(By.id("ig")).click();
		d.navigate().back();
		d.navigate().forward();
		d.navigate().refresh();
		Thread.sleep(4000);
		d.close();
		

	}

}
