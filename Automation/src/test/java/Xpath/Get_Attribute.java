package Xpath;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Attribute {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		                                                                       //String tagname = d.findElement(By.name("login")).getTagName();
		Thread.sleep(3000);
		String value = d.findElement(By.xpath("//img[@alt='Facebook']")).getAttribute("class"); //.getTagName();         //getCssValue("direction");
		//System.out.println(tagname);
		System.out.println(value);
		Thread.sleep(3000);
		d.quit();
		

	}

}
