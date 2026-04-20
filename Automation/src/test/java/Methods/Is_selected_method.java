package Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Is_selected_method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		d.findElement(By.xpath("//section[text()='Check Box']")).click();
		Thread.sleep(3000);
		d.findElement(By.id("domain_a")).click();
		

		boolean output = d.findElement(By.id("domain_a")).isSelected();
		Thread.sleep(3000);
		if(output==true) {
			System.out.println("it is selected");
			
		}
		else {
			System.out.println("it is not selected");
		}
		Thread.sleep(3000);
		d.quit();
		

	}

}
