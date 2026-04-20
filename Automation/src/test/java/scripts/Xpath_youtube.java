package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_youtube {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.youtube.com/");
		d.findElement(By.name("search_query")).sendKeys("tom and jerry");
		d.findElement(By.xpath("//button[@aria-label='Search' and @ title='Search']")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//img[@src='https://i.ytimg.com/vi_webp/z88LoAVyCNk/movieposter_en.webp']")).click();
		Thread.sleep(2000);
		d.findElement(By.xpath("//button[@class='ytp-fullscreen-button ytp-button']")).click();
		Thread.sleep(50000);
		d.quit();
		
		

	}

}
