package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Attributes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.youtube.com/");
		Thread.sleep(3000);
		d.findElement(By.xpath("//input[@spellcheck='false']")).sendKeys("tom and jerry");
		Thread.sleep(3000);
		d.findElement(By.xpath("//button[@title='Search']")).click();
		//d.findElement(By.xpath("//yt-formatted-string[@arial-lable='Tom and jerry|Mega Compilation|Vol. 7| Warner Classics 48 minutes'")).sendKeys("tom and jerry");
		Thread.sleep(6000);
		d.findElement(By.xpath("//img[@src='https://i.ytimg.com/vi/5JdDV-wRGVw/hqdefault.jpg?sqp=-oaymwEcCNACELwBSFXyq4qpAw4IARUAAIhCGAFwAcABBg==&rs=AOn4CLCqRQZApR2g4BIRU6ird6u3QUVolA']")).click();
		//d.findElement(By.xpath("//img[@src='https://i.ytimg.com/vi/5JdDV-wRGVw/hqdefault.jpg?sqp=-oaymwEcCNACELwBSFXyq4qpAw4IARUAAIhCGAFwAcABBg==&rs=AOn4CLCqRQZApR2g4BIRU6ird6u3QUVolA']")).click();
		Thread.sleep(6000);
		//d.findElement(By.xpath("//video[@style='width: 640px; height: 360px; left: 0px; top: 0px;']")).click();
		//Thread.sleep(5000);
		d.quit();


	}

}
