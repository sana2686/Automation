package Practice_selinium;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Property_file_usage {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Commondata c=new Commondata();
		 String data = c.datafromproperty("url");
		 d.get(data);
		 System.out.println(data);
		 String username = c.datafromproperty("un");
			d.findElement(By.id("username")).sendKeys(username);
         System.out.println(username);
         
			String pass = c.datafromproperty("pw");
			d.findElement(By.name("pwd")).sendKeys(pass);
			System.out.println(pass);
			d.findElement(By.xpath("//div[text()='Login ']")).click();
			Thread.sleep(5000);
			d.quit();
			


		
	}

}
