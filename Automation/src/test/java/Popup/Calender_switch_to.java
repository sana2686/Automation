package Popup;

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

public class Calender_switch_to {

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.careinsurance.com/");
		WebElement element = d.findElement(By.id("renew_nav"));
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
		d.findElement(By.id("policyNumber")).sendKeys("abc@123");
        Thread.sleep(3000);
        d.findElement(By.id("dob")).click();
        Thread.sleep(3000);
        d.findElement(By.xpath("//div[@class='rmdp-header-values']/child::span[text()='2026']")).click();
        Thread.sleep(3000);
        d.findElement(By.xpath("//button[@class='rmdp-arrow-container rmdp-left ']")).click();
        
        d.findElement(By.xpath("//span[text()='2012']")).click();
        d.findElement(By.xpath("//span[text()='March']")).click();
        d.findElement(By.xpath("//span[text()='June']")).click();
        d.findElement(By.xpath("//span[text()='12']")).click();
        Thread.sleep(5000);
		d.switchTo().window(pwin);
		Thread.sleep(5000);
		d.quit();
		
		
		
	}

}
