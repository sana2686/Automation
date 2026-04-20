package Practicing;

import org.openqa.selenium.chrome.ChromeDriver;


public class launchBrowser {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver d=new ChromeDriver();
		d.get("https://www.instagram.com/");
		Thread.sleep(5000);
		d.close();

	}

}
