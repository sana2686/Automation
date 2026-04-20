package WebElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_suggestion_amazone {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.amazon.in/");
		Thread.sleep(3000);
		d.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone 17");
		Thread.sleep(3000);
		List<WebElement> allsugg = d.findElements(By.id("nav-flyout-searchAjax"));
		Thread.sleep(3000);
		int count = allsugg.size();
		System.out.println(count);
		for(int i=0;i<count;i++) {
			String sugg = allsugg.get(i).getText();
			System.out.println((i+1)+") "+sugg);
			
			
		}
		Thread.sleep(2000);
		d.quit();

	}

}
