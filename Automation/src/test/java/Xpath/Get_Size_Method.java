package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Size_Method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.amazon.in/");
		 Thread.sleep(3000);
		 int height = d.findElement(By.id("nav-logo-sprites")).getRect().getHeight();//getLocation().getX();
		 Thread.sleep(3000);
		 int width= d.findElement(By.id("nav-logo-sprites")).getRect().getWidth();//getLocation().getY();
		 Thread.sleep(3000);
		 System.out.println(height);
		 System.out.println(width);
		 Thread.sleep(3000);
		 d.quit();
		 


	}

}
