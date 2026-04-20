package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Play_video {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.youtube.com/");
		Thread.sleep(5000);
		d.findElement(By.name("search_query")).sendKeys("chikiri chikiri telugu");
		Thread.sleep(2000);
		d.findElement(By.xpath("(//button[@aria-label='Search'])[1]")).click();
		Thread.sleep(2000);
		d.findElement(By.xpath("(//img[@alt='true'])[1]")).click();
		Thread.sleep(2000);
		d.findElement(By.xpath("//button[@class='ytp-fullscreen-button ytp-button']")).click();
		Thread.sleep(20000);
		d.quit();
	}

}
