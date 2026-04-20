package Popup;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Parent_child_id {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Popups']")).click();
		d.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		d.findElement(By.xpath("//a[text()='Multiple Windows']")).click();
		d.findElement(By.xpath("//button[text()='Shop Now']")).click();
		Set<String> windowids = d.getWindowHandles();
		for(String win:windowids) {
		System.out.println(win);
		Thread.sleep(2000);
		d.close();
}
		d.quit();
		
	}
	}


