package testngScripts;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.google.common.io.Files;

import Practice_selinium.Chrome;

public class CaptureScreenshot {
	@Test
	public void getScreenshot() throws IOException, InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://www.facebook.com/");
		Thread.sleep(2000);
		TakesScreenshot t = (TakesScreenshot)d;
		Thread.sleep(2000);
		File src = t.getScreenshotAs(OutputType.FILE);
		Thread.sleep(2000);
		File dest = new File("./ScreenShot/image.png");
		Thread.sleep(2000);
		Files.copy(src, dest);
		Thread.sleep(2000);
		d.quit();
	
		
	}
	

}
