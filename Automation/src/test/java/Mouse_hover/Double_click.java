package Mouse_hover;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Double_click {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Button']")).click();
	    d.findElement(By.xpath("//a[text()='Double Click']")).click();
		 WebElement element = d.findElement(By.id("btn_b"));
		Actions  a=new Actions(d);
		a.doubleClick(element).perform();
		Thread.sleep(4000);
		d.quit();
		
		

	}

}
