package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_3_2_26 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.amazon.in/");
	    Thread.sleep(6000);
	    d.findElement(By.id("twotabsearchtextbox")).sendKeys("dress");
	    Thread.sleep(5000);
	    d.findElement(By.id("nav-search-submit-button")).click();
	    Thread.sleep(3000);
	    String price = d.findElement(By.xpath("(//span[contains(text(),'Women Embroidery Solid Anarkali Kurta and Pant Set with Dupatta')])[2]/../../../../../div[2]/div[4]/div/div[1]/a/span[1]")).getText();
	    System.out.println(price);
	    Thread.sleep(3000);
	    d.quit();
	    

	}

}
