package Practice_selinium;

import org.openqa.selenium.chrome.ChromeDriver;

public class Launch_chrome {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.instagram.com/");
		Thread.sleep(5000);
        String title=driver.getTitle();
        System.out.println(title);
		driver.close();
		

	}

}
