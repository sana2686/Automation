package Methods;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_handles {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		d.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//a[text()='Multiple Windows']")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//button[text()='Shop Now']")).click();
		Thread.sleep(3000);
		Set<String> windowids = d.getWindowHandles();
		for(String win:windowids) {
		
			
			
			
			//System.out.println(win);
			d.switchTo().window(win);
			Thread.sleep(3000);
			d.close();
			
			
		}
		
		//System.out.println(windowids);
		//Thread.sleep(5000);
		//d.quit();


		

	}

}
