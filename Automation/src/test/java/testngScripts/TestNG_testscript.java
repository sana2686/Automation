package testngScripts;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestNG_testscript {
	@Test
	public void createcustomer() {
		Reporter.log("hi",true);//this will print console and report
		Reporter.log("hello",false);//this will print only report
		Reporter.log("good afternoon");//this will print only report
		System.out.println("bye");//this will print only console not on report
		
	}

}
