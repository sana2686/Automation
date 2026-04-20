package testngScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class All_testscript_using_parallel {
	@Test(groups = "smoke")
	public void create() throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https:wwww.facebook.com/");
		Thread.sleep(2000);
		d.quit();
		
		Reporter.log("customer created",true);
	}
	@Test(groups = "functionality")
	public void delete() throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https:wwww.facebook.com/");
		Thread.sleep(2000);
		d.quit();
		
		Reporter.log("customer deleted",true);
	}
	@Test(groups = "system")
	public void add() throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https:wwww.facebook.com/");
		Thread.sleep(2000);
		d.quit();
		
		Reporter.log("customer added",true);
	}
	@Test(groups = "integration")
	public void update() throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https:wwww.facebook.com/");
		Thread.sleep(2000);
		d.quit();
		
		Reporter.log("customer updated",true);
	}
	@Test(groups = {"smoke","regression"})
	public void modify() throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https:wwww.facebook.com/");
		Thread.sleep(2000);
		d.quit();
		
		Reporter.log("customer modified",true);
	}
	
	
	
	


	}
