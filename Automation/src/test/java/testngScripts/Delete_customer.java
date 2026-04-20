package testngScripts;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Delete_customer {
	@Test(priority = 5,invocationCount = 5) //this invocation is used for we execute this script number of times we want to execute we use this method
	public void create() {
		Reporter.log("customer created",true);
	}
	@Test(priority = 3)
	public void delete() {
		//to fail the script we will use this method wantedly or intensially we do that time we use
		Reporter.log("customer deleted",true);
	}
	@Test(priority = 2)
	public void add() {
		Reporter.log("customer added",true);
	}
	@Test//this method is used for not to run the script(it is there in program but it is not run)
	public void update() {
		Reporter.log("customer updated",true);
	}
	@Test(priority = 1)
	public void modify() {
		Reporter.log("customer modified",true);
	}
	
	
	
	

}



