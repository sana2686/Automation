package scripts;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(7000);
		driver.get("https://www.instagram.com/");
		Thread.sleep(5000);
		driver.close();
	}

}
