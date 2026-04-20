package Popup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import Practice_selinium.Chrome;

public class Notification_popup {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--disable-notifications");
		WebDriver d=new ChromeDriver(option);
		d.manage().window().maximize();
		d.get("https://www.yatra.com/");
		Thread.sleep(5000);
		d.close();

	}

}
