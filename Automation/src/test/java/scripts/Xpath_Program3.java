package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Program3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demowebshop.tricentis.com/");
		Thread.sleep(4000);
		d.findElement(By.linkText("Books")).click();
		Thread.sleep(4000);
		d.findElement(By.partialLinkText("Computing ")).click();
        Thread.sleep(5000);
        d.findElement(By.xpath("//input[@value='Add to cart']")).click();
        Thread.sleep(6000);
        d.quit();

	}

}
