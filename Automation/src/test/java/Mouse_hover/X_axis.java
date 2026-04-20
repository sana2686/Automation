package Mouse_hover;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_axis {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Scroll']/parent::li")).click();
		d.findElement(By.xpath("(//section[text()='Scroll'])[2]")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//a[text()='Horizontal']")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//a[text()='Open In New Tab']")).click();
		Thread.sleep(3000);
		JavascriptExecutor j=(JavascriptExecutor)d;
		Set<String> allwin = d.getWindowHandles();
		Iterator<String> itr = allwin.iterator();
		String pwin = itr.next();
		String cwin = itr.next();
		d.switchTo().window(cwin);
		
		j.executeScript("window.scrollBy(1000,0)");
		Thread.sleep(6000);
		d.quit();


	}

}
