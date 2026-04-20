package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_amazon {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		Thread.sleep(6000);
		d.get("https://www.amazon.in/");
		Thread.sleep(5000);
		d.findElement(By.id("twotabsearchtextbox")).sendKeys("car for kids");
		Thread.sleep(3000);
		d.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(3000);
		String price = d.findElement(By.xpath("//span[contains(text(),'FAMOUS QUALITY Big Size Remote')]/../../../../../../../../../../div[2]/div[1]/div[1]/div[3]/span/a/div[1]/div[1]/span[1]")).getText();
		Thread.sleep(5000);
		d.quit();
}
}