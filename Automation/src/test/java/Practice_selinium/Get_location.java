package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_location {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.zomato.com/");
		int x = d.findElement(By.xpath("(//img[@loading='eager'])[5]")).getLocation().getX();
		int y = d.findElement(By.xpath("(//img[@loading='eager'])[5]")).getLocation().getY();
		System.out.println(x);
		System.out.println(y);
		d.quit();



	}

}
