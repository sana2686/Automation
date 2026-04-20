package Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_tagname_method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		//String tagname = d.findElement(By.name("login")).getTagName();
		String tagname = d.findElement(By.xpath("//img[@alt='Facebook']")).getTagName();
		System.out.println(tagname);
		Thread.sleep(8000);
		d.quit();
		

	}

}


