package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Web {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/admin/Desktop/creating_code_instagram.html");
		WebElement element=driver.findElement(By.id("yt"));
		WebElement element1 = driver.findElement(By.id("ig"));
		element.click();
		Thread.sleep(5000);
		driver.quit();
		

	}

}
