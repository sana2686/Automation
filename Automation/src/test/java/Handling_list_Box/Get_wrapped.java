package Handling_list_Box;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Get_wrapped {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		//d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		//Thread.sleep(3000);
		WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[text()='Dropdown']")));
		
		d.findElement(By.xpath("//section[text()='Dropdown']")).click();
		
		Thread.sleep(3000);
		WebElement element = d.findElement(By.xpath("//label[text()='Country']/following-sibling::select"));
		Select s=new Select(element);
		String text = s.getWrappedElement().getText();
		System.out.println(text);
		Thread.sleep(2000);
		d.quit();
		
	

}
}