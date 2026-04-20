package testngScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Parellel_execution {
	@Test(groups = "smoke") //this invocation is used for we execute this script number of times we want to execute we use this method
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
		
		//to fail the script we will use this method wantedly or intensially we do that time we use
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
	@Test(groups = "integration")//this method is used for not to run the script(it is there in program but it is not run)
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
