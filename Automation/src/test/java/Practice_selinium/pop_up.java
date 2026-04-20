package Practice_selinium;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class pop_up {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
        d.findElement(By.xpath("//section[text()='Popups']")).click();
        d.findElement(By.xpath("//section[text()='Javascript']")).click();
        d.findElement(By.xpath("//td[text()='Levis Shirt']/preceding-sibling::td/child::input")).click();
		d.findElement(By.id("deleteButton")).click();
		Alert a = d.switchTo().alert();
		//String text = a.getText();
		//System.out.println(text);
		a.dismiss();
		Thread.sleep(4000);
		d.quit();	

	}

}
