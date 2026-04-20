package Practice_selinium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_hover {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://www.vtiger.com/");
		WebElement element = d.findElement(By.id("companyDropdown"));
		Actions a=new Actions(d);
		a.moveToElement(element).perform();
		d.findElement(By.xpath("//a[text()='Contact Us']")).click();
		String text = d.findElement(By.xpath("//p[contains(text(),'9243602352')]")).getText();
		System.out.println(text);
		Thread.sleep(4000);
		d.quit();
		
		

	}

}
