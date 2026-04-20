package Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Is_disabled_is_enabled {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		d.findElement(By.xpath("//section[text()='Text Field']")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//li[text()='Disabled']")).click();
		Thread.sleep(3000);
		boolean result = d.findElement(By.id("name")).isEnabled();
		Thread.sleep(3000);
		if(result==true) {
			System.out.println("it is enabled");
		}
		else {
			System.out.println("it is disabled");
		}
		Thread.sleep(3000);
		d.quit();

	}

}
