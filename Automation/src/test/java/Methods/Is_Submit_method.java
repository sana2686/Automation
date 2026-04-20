package Methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Is_Submit_method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.titleContains("Text"));
		//Thread.sleep(5000);
		d.findElement(By.xpath("//section[text()='Button']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Submit Click']")));
		//Thread.sleep(5000);
		d.findElement(By.xpath("//a[text()='Submit Click']")).click();
		//Thread.sleep(5000);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sat_a")));
		d.findElement(By.id("sat_a")).click();
		//Thread.sleep(3000);
		d.findElement(By.id("btn_abh")).submit();
		//Thread.sleep(3000);
		d.quit();
		
		
		
		
		





	}

}
