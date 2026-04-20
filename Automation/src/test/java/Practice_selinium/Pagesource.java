package Practice_selinium;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pagesource {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.youtube.com/");
		String code = d.getPageSource();
		System.out.println(code);
		Thread.sleep(3000);
		d.close();
	}

}
