package Practice_selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HRX_myntra {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.myntra.com/");
		Thread.sleep(3000);
		d.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys("tshirt for men");
		Thread.sleep(3000);
		d.findElement(By.xpath("//a[@class='desktop-submit']")).click();
		Thread.sleep(5000);
		d.findElement(By.xpath("(//label[@class='vertical-filters-label common-customCheckbox'])[6]")).click();
		Thread.sleep(5000);
		String tshirt = d.findElement(By.xpath("(//h3[text()='HRX by Hrithik Roshan'])[1]")).getText();
		System.out.println(tshirt);
		Thread.sleep(6000);
		d.quit();
	}

}
