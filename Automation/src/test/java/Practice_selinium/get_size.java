package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_size {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		int value = d.findElement(By.id("email")).getSize().getHeight();
		System.out.println(value);
		Thread.sleep(4000);
		d.quit();
		


}
}