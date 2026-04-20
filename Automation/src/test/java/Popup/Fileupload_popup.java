package Popup;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fileupload_popup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Popups']")).click();
		d.findElement(By.xpath("//section[text()='File Uploads']")).click();
		Thread.sleep(3000);
		File f=new File("./src/test/resources/Testdata/SaraswathiGiddaluruResume (1).pdf");
		String path = f.getAbsolutePath();
		d.findElement(By.id("resume")).sendKeys(path);
		Thread.sleep(5000);
		d.close();
		

	}

}
