package Excel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Data_driven_testing.Methods;

public class Acti_time_app__too_less_code {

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
		d.findElement(By.xpath("//span[text()='Tasks']")).click();
		d.findElement(By.xpath("//div[@class='addNewButton']")).click();
		d.findElement(By.xpath("//div[text()='New Customer']")).click();
		String data = m.readReadfromexcel("CustomerDetails",2,1);
		d.findElement(By.xpath("//input[@class='inputFieldWithPlaceholder newNameField inputNameField']")).sendKeys(data);
		System.out.println(data);
		String desc = m.readReadfromexcel("CustomerDetails",2,2);
		d.findElement(By.xpath("//textarea[@placeholder='Enter Customer Description']")).sendKeys(desc);
    	System.out.println(desc);

		d.findElement(By.xpath("//div[text()='Create Customer']")).click();
		double number = m.readReadfromexcelnumeric("CustomerDetails",2, 0);
		System.out.println(number);
		Thread.sleep(5000);
		d.quit();

		
		
		



	}
	}


