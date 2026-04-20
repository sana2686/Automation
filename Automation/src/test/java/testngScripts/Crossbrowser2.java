package testngScripts;

import org.openqa.selenium.By;
import org.testng.ITestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Actitime.genericlibrary.Baseclass;
@Listeners(ListenerImplementation.class)
public class Crossbrowser2   extends Baseclass  {
	
	@Test
	public void clickonTasks() throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[text()='Tasks']")).click();
		
	}
	@Test
	public void clickonReporters() throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[text()='Reports']")).click();
	}
	@Test
	public void viewtimetack() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='View Time-Track']")).click();

		
		
	}
	@Test
	public void lockTimeTrack() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Lock Time-Track']")).click();
	



}
}


