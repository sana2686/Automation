package testngScripts;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assert_soft {
	@Test
	public void expect() throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://www.facebook.com/");
		String expectedtitle = "Facebook";
		
		String actualtitle = d.getTitle();
		SoftAssert s=new SoftAssert();
		s.assertEquals(actualtitle, expectedtitle);
		Thread.sleep(5000);
		d.quit();
		s.assertAll();
	
	

	}

}
