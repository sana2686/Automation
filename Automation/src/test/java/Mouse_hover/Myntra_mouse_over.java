package Mouse_hover;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Myntra_mouse_over {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://www.myntra.com/");
		WebElement men = d.findElement(By.xpath("//a[text()='Beauty']/parent::div[@class='desktop-navLink']"));//(By.xpath("//div[@class='desktop-navContent']/child::div//a[text()='Men']"));
		Actions a=new Actions(d);
		a.moveToElement(men).perform();
		Thread.sleep(4000);
		d.quit();
		

	}

}
