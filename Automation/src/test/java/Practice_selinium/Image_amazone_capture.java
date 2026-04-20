package Practice_selinium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Image_amazone_capture {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.amazon.in/");
		Thread.sleep(4000);
		List<WebElement> img = d.findElements(By.tagName("img"));
		System.out.println(img.size());
		Thread.sleep(5000);
		d.quit();
	

	}

}
