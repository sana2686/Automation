package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import scripts.Web;

public class Xpath_axes_newproduct {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		d.findElement(By.name("q")).sendKeys("dress for women");
		d.findElement(By.xpath("//button[@type='submit']")).click();
		String price = d.findElement(By.xpath("//div[text()='PURSHOTTAM WALA']/ancestor::div[@class='bLCLBY nr15la']/descendant::div/descendant::a[@class='k7mUBC']/descendant::div[@class='hZ3P6w']")).getText();
		System.out.println(price);
		Thread.sleep(3000);
		d.quit();
		
	}

}
