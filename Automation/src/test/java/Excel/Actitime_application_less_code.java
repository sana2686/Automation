package Excel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Data_driven_testing.Methods;

public class Actitime_application_less_code {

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
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet("CustomerDetails").getRow(3).getCell(1).getStringCellValue();

		d.findElement(By.xpath("//input[@class='inputFieldWithPlaceholder newNameField inputNameField']")).sendKeys(data);
		System.out.println(data);
		String desc = wb.getSheet("CustomerDetails").getRow(3).getCell(2).getStringCellValue();

		d.findElement(By.xpath("//textarea[@placeholder='Enter Customer Description']")).sendKeys(desc);
    	System.out.println(desc);

		d.findElement(By.xpath("//div[text()='Create Customer']")).click();
		Thread.sleep(5000);
		d.quit();

		
		
		



	}

}
