package Handling_list_Box;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multiple_methods_using {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		d.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//a[text()='Multi Select']")).click();
		Thread.sleep(3000);
		WebElement alloption = d.findElement(By.id("select-multiple-native"));
		Select s=new Select(alloption);
		s.selectByIndex(1);
		Thread.sleep(3000);
		s.selectByValue("Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops");
		Thread.sleep(3000);
		s.selectByVisibleText("Mens Cotton Jacket...");
		Thread.sleep(3000);
		s.selectByContainsVisibleText("Slim ");
		Thread.sleep(3000);
		s.selectByIndex(5);
		/*s.deselectByIndex(1);
		s.deselectByValue("Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops");
		s.deselectByVisibleText("Mens Cotton Jacket...");
		s.deSelectByContainsVisibleText("Slim");*/
		//s.deselectAll();*/
		List<WebElement> alloptions = s.getAllSelectedOptions();
		int count=alloptions.size();
		System.out.println(count);
		for(int i=0;i<count;i++) {
			String selectedcart = alloptions.get(i).getText();
			System.out.println(selectedcart);
		}
		
		
		
		Thread.sleep(4000);
		d.quit();

	}

}
