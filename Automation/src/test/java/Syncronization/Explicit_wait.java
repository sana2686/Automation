package Syncronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicit_wait {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		

		WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.titleIs("DemoApps | Qspiders | Text Box"));
		d.findElement(By.xpath("//section[text()='Dropdown']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Country']/following-sibling::select")));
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


