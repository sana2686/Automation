package Methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_handle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		String windowid = d.getWindowHandle();
		System.out.println(windowid);
		Thread.sleep(3000);
		d.quit();
		

	}

}
