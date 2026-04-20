package testngScripts;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Modify {
	@Test(priority = 5,invocationCount = 5,groups = "smoke") //this invocation is used for we execute this script number of times we want to execute we use this method
	public void create() {
		Reporter.log("customer created",true);
	}
	@Test(priority = 3,groups = "functionality")
	public void delete() {
		//to fail the script we will use this method wantedly or intensially we do that time we use
		Reporter.log("customer deleted",true);
	}
	@Test(priority = 2,groups = "regression")
	public void add() {
		Reporter.log("customer added",true);
	}
	@Test(groups = "integration")//this method is used for not to run the script(it is there in program but it is not run)
	public void update() {
		Reporter.log("customer updated",true);
	}
	@Test(priority = 1,groups = {"smoke","regression"})
	public void modify() {
		Reporter.log("customer modified",true);
	}
	
	
	
	

}






