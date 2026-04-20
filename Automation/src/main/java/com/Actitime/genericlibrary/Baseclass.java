package com.Actitime.genericlibrary;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class Baseclass {
	public static WebDriver driver;
	
	
	@BeforeSuite
	public void connectToDatabase() {
		Reporter.log("database connected sucessfully",true);
	}
	//@Parameters("browser")
	@BeforeTest
	public void launchBrowsernavigateToActitime(@Optional("chrome") String BROWSER ) {
		if (BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
			
		}
		else if (BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
			
		} else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
			

		}else {
			driver=new ChromeDriver();
		}
		
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://online.actitime.com/rutti");
		Reporter.log(" browser launched and nav to acttime",true);
	}
	@BeforeMethod
	public void loginToActitime() {
		driver.findElement(By.id("username")).sendKeys("rohith@yopmail.com");
		driver.findElement(By.name("pwd")).sendKeys("VRSbBvEV");
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		Reporter.log("login is sucessfully",true);
		
	}
	@AfterMethod
	public void logoutToactitime() {
		driver.findElement(By.xpath("//button[@data-testid='popup_menu_button_profile']")).click();
		driver.findElement(By.xpath("//div[text()='Logout']")).click();
		Reporter.log("logout sucessfully",true);
	}
	@AfterTest
	public void closetheBrowser() {
		driver.quit();
		Reporter.log("browser is closed",true);
		
	}
	@AfterSuite
	public void disconnectDatabase() {
		Reporter.log("disconnected to database",true);
	}
	

}
