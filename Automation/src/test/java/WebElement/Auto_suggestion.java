package WebElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_suggestion {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		d.findElement(By.name("q")).sendKeys("iphone 17");
		Thread.sleep(2000);
		List<WebElement> allsugg = d.findElements(By.xpath("//li[@class='Swx5kP']"));
		Thread.sleep(2000);
		int count = allsugg.size();
		System.out.println(count);
		for(int i=0;i<count;i++) {
			String sugg = allsugg.get(i).getText();
			System.out.println((i+1)+") "+sugg);
			
		}
		Thread.sleep(3000);
		d.quit();

		

		

	}

}
