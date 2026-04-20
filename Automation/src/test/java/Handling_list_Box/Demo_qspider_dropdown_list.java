package Handling_list_Box;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demo_qspider_dropdown_list {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		//d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		//Thread.sleep(3000);
		//WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(5));
		//wait.until(ExpectedConditions.titleIs("DemoApps | Qspiders | Text Box"));
		int i=0;
		while(i<500) {
			try {
				d.findElement(By.xpath("//section[text()='Dropdown']")).click();

			break;	
			} catch (Exception e) {
				i++;
			}

			
		}

		d.findElement(By.xpath("//section[text()='Dropdown']")).click();
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Country']/following-sibling::select")));
		//Thread.sleep(3000);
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
		Thread.sleep(3000);

		Select s=new Select(country);
		Thread.sleep(3000);

		s.selectByValue("India");
		Thread.sleep(3000);
		//s.selectByIndex(6);
		WebElement state = d.findElement(By.xpath("//label[text()='State']/following-sibling::select"));
		Select s2=new Select(state);
		System.out.println(state);
		Thread.sleep(3000);
		s2.selectByIndex(5);
		WebElement city = d.findElement(By.xpath("//label[text()='City']/following-sibling::select"));
		Select s3=new Select(city);
		s3.selectByIndex(5);
		Thread.sleep(3000);
		d.quit();
		
	}
	

}
