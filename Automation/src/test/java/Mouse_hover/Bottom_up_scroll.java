package Mouse_hover;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Bottom_up_scroll {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.bbc.com/");
		Thread.sleep(3000);
		JavascriptExecutor j=(JavascriptExecutor)d;
		Thread.sleep(3000);
		j.executeScript("window.scrollBy(0,5000)");
		Thread.sleep(8000);
		j.executeScript("window.scrollTo(0,0)");
		Thread.sleep(8000);
		d.quit();
		

	}

}
