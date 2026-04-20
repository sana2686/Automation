package Handling_list_Box;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleList_using_value_andvisibletext {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		d.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(3000);
		WebElement country = d.findElement(By.xpath("//label[text()='Country']/following-sibling::select"));
		Select s=new Select(country);
		s.selectByValue("India");
		WebElement state = d.findElement(By.xpath("//label[text()='State']/following-sibling::select"));
		Select s2=new Select(state);
		s2.selectByVisibleText("Andhra Pradesh");
		Thread.sleep(3000);
		WebElement city = d.findElement(By.xpath("//label[text()='City']/following-sibling::select"));
		Select s3=new Select(city);
		s3.selectByVisibleText("Anantapur");
		Thread.sleep(3000);
		d.quit();
		

	}

}
