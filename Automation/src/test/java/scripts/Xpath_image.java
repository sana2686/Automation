package scripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_image {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		Thread.sleep(2000);
		d.get("https://www.amazon.in/");
		Thread.sleep(2000);
	    List<WebElement> i=d.findElements(By.tagName("img"));
        System.out.println("number of images:"+i.size());
        Thread.sleep(5000);
		d.quit();
		

	}

}
