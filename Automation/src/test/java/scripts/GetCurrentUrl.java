package scripts;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetCurrentUrl {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://www.youtube.com/");
		Thread.sleep(4000);
		String url=driver.getCurrentUrl();
		System.out.println(url);
		Thread.sleep(5000);
		driver.quit();
	}

}
