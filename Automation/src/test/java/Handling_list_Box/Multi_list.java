package Handling_list_Box;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multi_list {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		d.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//a[text()='Multi Select']")).click();
		Thread.sleep(3000);
		
		WebElement product = d.findElement(By.id("select-multiple-native"));
	
		Select s=new Select(product);
		s.selectByVisibleText("Mens Cotton Jacket...");
		s.selectByVisibleText("Rain Jacket Women Wi...");
		s.selectByVisibleText("Fjallraven - Foldsac...");
		d.findElement(By.xpath("//button[text()='Add']")).click();
		Thread.sleep(6000);
		d.quit();

		

	}

}
