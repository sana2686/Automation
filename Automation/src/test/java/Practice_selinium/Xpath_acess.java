package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_acess {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		d.findElement(By.name("q")).sendKeys("iphone 17");
		  Thread.sleep(8000);
		d.findElement(By.xpath("//button[@type='submit']")).click();
		  Thread.sleep(3000);
		  String cost= d.findElement(By.xpath("//div[text()='Apple iPhone 17 (Sage, 256 GB)']/ancestor::a/descendant::div[@class='hZ3P6w DeU9vF']")).getText();
		//String cost = d.findElement(By.xpath("//div[text()='Apple iPhone 17 (Sage, 256 GB)']/ancestor::a/child::div[@class='ZFwe0M row']/child::div[@class='col col-5-12 mao5dl']/child::div[@class='oFEPlD']/child::div/child::div")).getText();
        System.out.println(cost);
        Thread.sleep(3000);
        d.quit();
        
	}

}
