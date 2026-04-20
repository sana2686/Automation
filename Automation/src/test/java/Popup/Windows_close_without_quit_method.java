package Popup;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windows_close_without_quit_method {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Popups']")).click();
		d.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		d.findElement(By.xpath("//a[text()='Multiple Windows']")).click();
		d.findElement(By.xpath("//button[text()='Shop Now']")).click();
		Set<String> allwinid = d.getWindowHandles();
		//String pwin = d.getWindowHandle();
		for(String win:allwinid) {
			d.switchTo().window(win);
			if(!win.equals(win)) {
				d.close();
				Thread.sleep(3000);

			}
			Thread.sleep(3000);
			d.quit();
			
			}
		}
	}

	


