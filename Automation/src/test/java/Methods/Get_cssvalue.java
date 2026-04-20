package Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_cssvalue {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");                                                                      
		String value = d.findElement(By.xpath("//img[@alt='Facebook']")).getCssValue("margin");  
		System.out.println(value);
		Thread.sleep(3000);
		d.quit();
		

	}

}


