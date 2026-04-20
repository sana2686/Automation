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

public class Actime_application_with_excel_data {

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
		Thread.sleep(2000);
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
		Thread.sleep(2000);
		Workbook wb = WorkbookFactory.create(fis);
		Thread.sleep(2000);
		Sheet sh = wb.getSheet("CustomerDetails");
		Thread.sleep(2000);
		Row ro = sh.getRow(3);
		Thread.sleep(2000);
		Cell ce = ro.getCell(1);
		Thread.sleep(2000);
		String data = ce.getStringCellValue();
		System.out.println(data);
		Thread.sleep(2000);
		Cell description = ro.getCell(2);
		Thread.sleep(2000);
		String desc = description.getStringCellValue();
		System.out.println(desc);
		
		d.findElement(By.xpath("//input[@class='inputFieldWithPlaceholder newNameField inputNameField']")).sendKeys(data);
		Thread.sleep(5000);
		d.findElement(By.xpath("//textarea[@placeholder='Enter Customer Description']")).sendKeys(desc);
		Thread.sleep(5000);
		d.findElement(By.xpath("//div[text()='Create Customer']")).click();
		Thread.sleep(5000);
		d.quit();

		
		
		

	}

}
