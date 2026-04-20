package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_css_value {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		String value = d.findElement(By.xpath("//img[@alt='Facebook']")).getCssValue("height");
		Thread.sleep(3000);
		System.out.println(value);
		d.quit();
		
	}

}
