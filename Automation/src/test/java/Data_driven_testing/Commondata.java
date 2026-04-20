package Data_driven_testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Commondata {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/common.property");
		Properties p=new Properties();
		p.load(fis);
		String data = p.getProperty("url");
		System.out.println(data);
		String un = p.getProperty("un");
		System.out.println(un);
		String pass = p.getProperty("pw");
		System.out.println(pass);
		d.get(data);
		d.findElement(By.id("username")).sendKeys(un);
		d.findElement(By.name("pwd")).sendKeys(pass);
		d.findElement(By.xpath("//div[text()='Login ']")).click();
		Thread.sleep(10000);
		d.quit();
		
		
	

	}

}
