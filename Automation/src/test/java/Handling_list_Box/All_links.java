package Handling_list_Box;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class All_links {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();d.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		 List<WebElement> alllinks = d.findElements(By.xpath("//a"));
		 int count = alllinks.size();
		 for(int i=0;i<count;i++) {
			 String link = alllinks.get(i).getText();
			 System.out.println(link);
			 Thread.sleep(3000);
		 }
		 Thread.sleep(3000);
		 d.close();
			 
		 
		
		
	}

}
