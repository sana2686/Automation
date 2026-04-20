package Handling_list_Box;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multi_deselect {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		d.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(6000);
		d.findElement(By.xpath("//a[text()='Multi Select']")).click();
		Thread.sleep(5000);
		WebElement multi = d.findElement(By.id("select-multiple-native"));
		Select s=new Select(multi);
		s.selectByIndex(0);
		s.selectByValue("Mens Casual Slim Fit");
		s.selectByVisibleText("White Gold Plated Pr...");
		s.selectByContainsVisibleText("SanDisk ");
		Thread.sleep(3000);
		/*s.deselectByIndex(0);
		s.deselectByValue("White Gold Plated Princess");
		s.deselectByVisibleText("Mens Casual Slim Fit...");
		s.deSelectByContainsVisibleText("SanDisk");
		s.deselectAll();*/
		String option = s.getFirstSelectedOption().getText();
		System.out.println(option);
		/*List<WebElement> alloption = s.getAllSelectedOptions();
		Thread.sleep(3000);
		int count = alloption.size();
		System.out.println(count);
		for(int i=0;i<count;i++) {
			String option = alloption.get(i).getText();
			System.out.println((i+1)+") "+option);
			
		}*/
	
		
		Thread.sleep(5000);
		d.quit();



	}

}
