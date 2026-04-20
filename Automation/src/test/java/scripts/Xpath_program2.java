package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_program2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demowebshop.tricentis.com/");
		Thread.sleep(4000);
        d.findElement(By.linkText("Log in")).click();
		Thread.sleep(4000);
		d.findElement(By.xpath("//input[@value='Log in']")).click();
		Thread.sleep(4000);
		String error = d.findElement(By.xpath("//span[contains(text(),'unsuccessful')]")).getText();
		String error1 = d.findElement(By.xpath("//li[contains(text(),'customer')]")).getText();
		System.out.println(error);
		System.out.println(error1);

		Thread.sleep(4000);
		d.quit();
		
	}

}
