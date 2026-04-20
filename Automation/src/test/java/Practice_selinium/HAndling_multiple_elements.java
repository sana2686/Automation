package Practice_selinium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HAndling_multiple_elements {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		List<WebElement> alllinks = d.findElements(By.xpath("//a"));
		int count = alllinks.size();
		for(int i=0;i<count;i++) {
			String alllink = alllinks.get(i).getText();
			System.out.println((i+1)+")"+alllink);
			
		}
		Thread.sleep(3000);
		d.quit();
		

	}

}
