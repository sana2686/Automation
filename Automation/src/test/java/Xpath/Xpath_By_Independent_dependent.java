package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_By_Independent_dependent {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.amazon.in/");
		Thread.sleep(6000);
		d.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone 17");
		Thread.sleep(5000);
		d.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(3000);
		String price = d.findElement(By.xpath("(//span[contains(text(),'iPhone 17 Pro ')])[1]/../../../../../../../div[2]/div/div/div[3]/div[1]/div/div[1]/div[1]/div[1]/a/span")).getText();
		System.out.println(price);
		Thread.sleep(3000);
		d.quit();
	}

}
