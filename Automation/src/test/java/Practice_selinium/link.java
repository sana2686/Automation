package Practice_selinium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class link {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		List<WebElement> alllinks = d.findElements(By.xpath("//a"));
		int count = alllinks.size();
		System.out.println(count);
		for(int i=0;i<count;i++) {
			String link = alllinks.get(i).getText();
			System.out.println((i+1)+") "+link);
			Thread.sleep(5000);
			
		}
		Thread.sleep(5000);
        d.quit();

	}

}
