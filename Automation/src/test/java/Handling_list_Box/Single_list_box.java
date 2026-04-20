package Handling_list_Box;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Single_list_box {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		Thread.sleep(5000);
		d.findElement(By.xpath("//span[text()='Create new account']")).click();
		WebElement month = d.findElement(By.xpath("//span[text()='Month']"));
		Select s=new Select(month);
		s.selectByIndex(11);
		Thread.sleep(3000);
		d.quit();

	}

}
