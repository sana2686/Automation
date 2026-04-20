package testngScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pom_login {
	//declaration
	@FindBy(name="email")
	private WebElement untbx;
	@FindBy (name="pass")
	private WebElement pwtbx;
	@FindBy (xpath="//span[text()='Log in']")
	private WebElement lgbx;
	//initization
	public Pom_login(WebDriver d) {
		PageFactory.initElements(d, this);
	}
	//utilization
	public WebElement getUntbx() {
		return untbx;
	}
	public WebElement getPwtbx() {
		return pwtbx;
	}
	public WebElement getLgbx() {
		return lgbx;
	}
	
	

}
