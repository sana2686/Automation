package testngScripts;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Expected_Actual_using_if_else {
	@Test
	public void expected() throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://www.facebook.com/");
		String expectedtitle = "pacebook";
		
		String actualtitle = d.getTitle();
		if(expectedtitle.equals(actualtitle)) {
			Reporter.log("passed",true);
		}else {
			Reporter.log("failed",true);
		}
		Thread.sleep(4000);
		d.quit();
	
	}


	}


