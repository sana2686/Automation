package Syncronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class customwait {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
d.get("https://demoapps.qspiders.com/ui?scenario=1");
		int i=0;
		while(i<500) {
			try {
				d.findElement(By.xpath("//section[text()='Dropdown']")).click();

			break;	
			} catch (Exception e) {
				i++;
			}

			
		}

		
		int j=0;
		while(j<500) {
			try {
				 d.findElement(By.xpath("//label[text()='Country']/following-sibling::select"));
				 break;
			} catch (Exception e) {
				j++;
				
			}
		}
		WebElement country = d.findElement(By.xpath("//label[text()='Country']/following-sibling::select"));
		Select s=new Select(country);
		s.selectByIndex(7);
		WebElement state = d.findElement(By.xpath("//label[text()='State']/following-sibling::select"));
		Select s2=new Select(state);
		s2.selectByIndex(21);
		WebElement city = d.findElement(By.xpath("//label[text()='City']/following-sibling::select"));
		Select s3=new Select(city);
		s3.selectByIndex(11);
		d.quit();
		
	}
	
		
	}


