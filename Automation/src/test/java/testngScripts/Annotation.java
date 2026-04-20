package testngScripts;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotation {
	@BeforeSuite
	public void Connectedtodatabase(){
		Reporter.log("connected to database",true);
	}
	@BeforeTest
	public void launchbrowser() {
		Reporter.log("browser launched successfuly",true);
	}
	@BeforeMethod
	public void login() {
		Reporter.log("logged in successfully",true);
		
	}
	@Test
	public void customercreated() {
		Reporter.log("customer created",true);
		
		
	}
	@AfterMethod
	public void loggedout() {
		Reporter.log("logged out sucessfully",true);
	}
	@AfterTest
	public void browserclosed() {
		Reporter.log("browser closed sucessfully",true);
	}
	@AfterSuite
	public void databasedisconnect() {
		Reporter.log("database disconnected sucessfully",true);
	}
	

}
