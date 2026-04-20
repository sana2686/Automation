package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTest_locator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver Driver=new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.get("https://www.facebook.com/");
		//d.findElement(By.id("email")).sendkeys("Qspider@gmail.com");
		//		Thread.sleep(5000);
		//d.findElement(By.name("pass")).sendkeys("QSp123");
		//d.findElement(By.name("login)).click();
		//d.findElement(By.className("_42ft_4jy0_61th_4jy6_4jy1 selected_51sy")).click();
		Driver.findElement(By.linkText("Create new account")).click();
		//Driver.findElement(By.partialLinkText("new account")).click();
		Thread.sleep(5000);
		Driver.close();

	}

}
