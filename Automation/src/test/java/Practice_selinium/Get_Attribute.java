package Practice_selinium;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Attribute {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		String attribute = d.findElement(By.xpath("//img[@alt='Facebook']")).getAttribute("class");
		System.out.println(attribute);
		Thread.sleep(5000);
		d.quit();
		
		
	}

}
