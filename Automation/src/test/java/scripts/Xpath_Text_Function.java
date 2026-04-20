package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Text_Function {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demowebshop.tricentis.com/");
		Thread.sleep(8000);
		d.findElement(By.linkText("Log in")).click();
		d.findElement(By.xpath("//input[@value='Log in']"));
		//d.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		Thread.sleep(3000);

		String errmes = d.findElement(By.xpath("//span[contains(text(),'unsuccessful']")).getText();
		//String errmes2 = d.findElement(By.xpath("//li[contains(text(),'customer ']")).getText();

		System.out.println(errmes);
		//System.out.println(errmes2);
		
		Thread.sleep(3000);
		d.quit();
		

	}

}
