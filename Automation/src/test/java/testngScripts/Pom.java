package testngScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Pom {
	@Test
	public void facebook() throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		WebElement element = d.findElement(By.name("email"));
		d.navigate().refresh();
		element.sendKeys("abc@gmail.com");
		Thread.sleep(3000);
		d.quit();
	

}
}