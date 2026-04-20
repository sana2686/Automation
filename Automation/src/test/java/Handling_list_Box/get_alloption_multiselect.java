package Handling_list_Box;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class get_alloption_multiselect {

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
		List<WebElement> alloption = s.getOptions();
		int count=alloption.size();
		for(int i=0;i<count;i++) {
			String text = alloption.get(i).getText();
			System.out.println((i+1)+") "+text);

		}
		Thread.sleep(3000);
		d.quit();


	}

}
