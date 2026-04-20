package Data_driven_testing;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Property_file_new {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		Methods m=new Methods();
		String URL = m.readDataFromproperty("url");
		d.get(URL);
		System.out.println(URL);
		String username = m.readDataFromproperty("un");
		d.findElement(By.id("username")).sendKeys(username);
		System.out.println(username);
		String pass = m.readDataFromproperty("pw");
		d.findElement(By.name("pwd")).sendKeys(pass);
		System.out.println(pass);
		d.findElement(By.xpath("//div[text()='Login ']")).click();
		Thread.sleep(5000);
		d.quit();
		

		
	
	}

}
