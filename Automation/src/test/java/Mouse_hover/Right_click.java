package Mouse_hover;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Right_click {

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://www.facebook.com/");
		WebElement element = d.findElement(By.xpath("//span[text()='Forgotten password?']"));
		Actions a=new Actions(d);
		a.contextClick(element).perform();
		Robot r=new Robot();
		//r.keyPress(KeyEvent.VK_T);
		r.keyPress(KeyEvent.VK_W);
		Thread.sleep(3000);
		d.quit();
		
	

	}

}
