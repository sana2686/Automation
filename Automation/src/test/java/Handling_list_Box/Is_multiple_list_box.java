package Handling_list_Box;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Is_multiple_list_box {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		d.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//a[text()='Multi Select']")).click();
		Thread.sleep(3000);
		WebElement element = d.findElement(By.id("select-multiple-native"));
		Select s=new Select(element);
		boolean output = s.isMultiple();
		if(output==true) {
			System.out.println("dropdown is multiple");
		}
		else {
			System.out.println("dropdown is single");
		}
		Thread.sleep(3000);
		d.quit();
		
		

	}

}
