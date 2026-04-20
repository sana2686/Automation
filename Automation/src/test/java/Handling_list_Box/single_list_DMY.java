package Handling_list_Box;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class single_list_DMY {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		Thread.sleep(5000);
		d.findElement(By.xpath("//a[text()='Create new account']")).click();
		Thread.sleep(2000);
		WebElement day = d.findElement(By.id("day"));
		Select s=new Select(day);
		s.selectByIndex(10);
		Thread.sleep(3000);
		WebElement month = d.findElement(By.id("month"));
		Select s2=new Select(month);
		s2.selectByIndex(6);
		Thread.sleep(3000);
		WebElement year = d.findElement(By.id("year"));
		Select s3=new Select(year);
		s3.selectByIndex(32);
		Thread.sleep(3000);
		d.quit();


	}

}
