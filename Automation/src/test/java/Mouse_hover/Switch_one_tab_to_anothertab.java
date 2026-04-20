package Mouse_hover;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Switch_one_tab_to_anothertab {

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		WebElement element = d.findElement(By.xpath("//span[text()='Forgotten password?']"));
		Actions a=new Actions(d);
		a.contextClick(element).perform();
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_T);
		Set<String> allwin = d.getWindowHandles();
		Iterator<String> itr = allwin.iterator();
		String pwin = itr.next();
		String cwin = itr.next();
		d.switchTo().window(cwin);
		Thread.sleep(5000);
		d.switchTo().window(pwin);
		Thread.sleep(5000);
		d.quit();
		

	}

}
