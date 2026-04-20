package testngScripts;

import org.openqa.selenium.By;
import org.testng.ITestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Actitime.genericlibrary.Baseclass;
@Listeners(ListenerImplementation.class)

public class BaseclassUtilization extends Baseclass   {
	@Test
	public void clickonTasks() throws InterruptedException {
		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[text()='Tasks']")).click();
		 
	}
	
	
	@Test
	public void clickonReporters() throws InterruptedException {
		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[text()='Reports']")).click();
	}
	
}
